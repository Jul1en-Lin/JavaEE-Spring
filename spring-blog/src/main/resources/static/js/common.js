/**
 * ═══════════════════════════════════════════════════════
 * SPRING BLOG — Common Utilities
 * API 封装 · JWT 管理 · 通用工具
 * ═══════════════════════════════════════════════════════
 */

const API_BASE = '';  // 同源，无需前缀

// ─── Token / Auth ───────────────────────────────────────

const Auth = {
  TOKEN_KEY: 'blog_token',
  USER_ID_KEY: 'blog_user_id',

  getToken() {
    return localStorage.getItem(this.TOKEN_KEY);
  },

  getUserId() {
    return localStorage.getItem(this.USER_ID_KEY);
  },

  setAuth(token, userId) {
    localStorage.setItem(this.TOKEN_KEY, token);
    localStorage.setItem(this.USER_ID_KEY, String(userId));
  },

  clear() {
    localStorage.removeItem(this.TOKEN_KEY);
    localStorage.removeItem(this.USER_ID_KEY);
  },

  isLoggedIn() {
    return !!this.getToken();
  },

  /** 若未登录，跳转登录页 */
  requireLogin() {
    if (!this.isLoggedIn()) {
      window.location.href = '/login.html';
      return false;
    }
    return true;
  },

  logout() {
    this.clear();
    window.location.href = '/login.html';
  }
};


// ─── API 请求封装 ───────────────────────────────────────

const Api = {
  /**
   * 通用请求
   * @param {string} url
   * @param {object} options - fetch options
   * @returns {Promise<{code, errMsg, data}>}
   */
  async request(url, options = {}) {
    const headers = {
      'Content-Type': 'application/json',
      ...(options.headers || {})
    };

    // 自动注入 JWT Token
    const token = Auth.getToken();
    if (token) {
      headers['User-Token'] = token;
    }

    try {
      const resp = await fetch(API_BASE + url, {
        ...options,
        headers
      });

      // 拦截器返回 false (未登录) → 后端返回空 body 或 403
      if (resp.status === 401 || resp.status === 403) {
        Auth.clear();
        window.location.href = '/login.html';
        return null;
      }

      // 尝试解析为 JSON
      const text = await resp.text();
      if (!text) {
        // 空响应 — 可能是拦截器直接拒绝
        Auth.clear();
        window.location.href = '/login.html';
        return null;
      }

      const result = JSON.parse(text);

      // 统一 Result 格式: {code, errMsg, data}
      if (result.code !== undefined && result.code !== 200) {
        throw new ApiError(result.errMsg || '请求失败', result.code);
      }

      return result;
    } catch (err) {
      if (err instanceof ApiError) throw err;
      console.error('API请求异常:', err);
      throw new ApiError('网络请求失败，请检查网络连接');
    }
  },

  async get(url) {
    return this.request(url, { method: 'GET' });
  },

  async post(url, body) {
    return this.request(url, {
      method: 'POST',
      body: JSON.stringify(body)
    });
  }
};

class ApiError extends Error {
  constructor(message, code = -1) {
    super(message);
    this.name = 'ApiError';
    this.code = code;
  }
}


// ─── Blog API ───────────────────────────────────────────

const BlogApi = {
  /** 获取博客列表 */
  async getList() {
    const result = await Api.get('/blog/getList');
    // Compatible with wrapped (result.data) and unwrapped (result array)
    if (result && result.data !== undefined) return result.data;
    return result || [];
  },

  /** 获取博客详情 */
  async getBlogDetail(blogId) {
    const result = await Api.get(`/blog/getBlogDetail?blogId=${blogId}`);
    // Compatible with wrapped (result.data) and unwrapped (result object)
    if (result && result.data !== undefined) return result.data;
    return result || null;
  },

  /** 添加博客 */
  async add(blog) {
    const result = await Api.post('/blog/addBlog', blog);
    if (typeof result === 'boolean') return result;
    return result?.data || null;
  },

  /** 更新博客 */
  async update(blog) {
    const result = await Api.post('/blog/update', blog);
    if (typeof result === 'boolean') return result;
    return result?.data || null;
  },

  /** 删除博客 */
  async delete(blogId) {
    // Controller takes 'Integer id', so we pass it as query param or form data
    // common.js Api.post sends JSON body by default, but Spring MVC can bind query params too.
    const result = await Api.post(`/blog/delete?id=${blogId}`);
    if (typeof result === 'boolean') return result;
    return result?.data || null;
  }
};

const UserApi = {
  /** 登录 */
  async login(userName, password) {
    const result = await Api.post('/user/login', { userName, password });
    return result?.data || null;
  },

  /** 注册 */
  async register(userName, password, githubUrl) {
    const result = await Api.post('/user/register', { userName, password, githubUrl });
    if (typeof result === 'boolean') return result;
    return result?.data !== undefined ? result.data : result;
  },

  /** 获取用户信息 */
  async getUserInfo(userId) {
    const result = await Api.get(`/user/getUserInfo?userId=${userId}`);
    return result?.data || null;
  },

  /** 根据博客id获取作者信息 */
  async getAuthorInfo(blogId) {
    const result = await Api.get(`/user/getAuthorInfo?blogId=${blogId}`);
    return result?.data || null;
  }
};


// ─── UI Utilities ───────────────────────────────────────

const UI = {
  /** 显示 toast 通知 */
  toast(message, type = 'error', duration = 3500) {
    let container = document.querySelector('.toast-container');
    if (!container) {
      container = document.createElement('div');
      container.className = 'toast-container';
      document.body.appendChild(container);
    }

    const toast = document.createElement('div');
    toast.className = `toast toast-${type}`;
    toast.innerHTML = `
      <span>${type === 'error' ? '⚠' : '✓'}</span>
      <span>${this.escapeHtml(message)}</span>
    `;
    container.appendChild(toast);

    setTimeout(() => {
      toast.classList.add('leaving');
      setTimeout(() => toast.remove(), 300);
    }, duration);
  },

  /** 转义 HTML */
  escapeHtml(str) {
    const div = document.createElement('div');
    div.textContent = str;
    return div.innerHTML;
  },

  /** 截断文本 */
  truncate(str, maxLen = 120) {
    if (!str) return '';
    // 去除 HTML 标签后截断
    const plain = str.replace(/<[^>]+>/g, '');
    return plain.length > maxLen ? plain.slice(0, maxLen) + '…' : plain;
  },

  /** 格式化日期 */
  formatDate(dateStr) {
    if (!dateStr) return '';
    const d = new Date(dateStr);
    const now = new Date();
    const diff = now - d;

    // 1 分钟内
    if (diff < 60 * 1000) return '刚刚';
    // 1 小时内
    if (diff < 60 * 60 * 1000) return `${Math.floor(diff / 60000)} 分钟前`;
    // 24 小时内
    if (diff < 24 * 60 * 60 * 1000) return `${Math.floor(diff / 3600000)} 小时前`;
    // 7 天内
    if (diff < 7 * 24 * 60 * 60 * 1000) return `${Math.floor(diff / 86400000)} 天前`;

    // 其他
    const year = d.getFullYear();
    const month = String(d.getMonth() + 1).padStart(2, '0');
    const day = String(d.getDate()).padStart(2, '0');
    return year === now.getFullYear()
      ? `${month}-${day}`
      : `${year}-${month}-${day}`;
  },

  /** 设置导航栏滚动阴影效果 */
  initNavScroll() {
    const nav = document.querySelector('.nav');
    if (!nav) return;
    const onScroll = () => {
      nav.classList.toggle('scrolled', window.scrollY > 10);
    };
    window.addEventListener('scroll', onScroll, { passive: true });
    onScroll();
  },

  /** 设置导航栏用户名 */
  async initNavUser() {
    const userEl = document.querySelector('.nav-user-name');
    if (!userEl) return;
    const userId = Auth.getUserId();
    if (!userId) return;
    try {
      const user = await UserApi.getUserInfo(parseInt(userId));
      if (user) {
        userEl.textContent = user.userName;
      }
    } catch (e) {
      console.warn('获取用户信息失败', e);
    }
  },

  /** 初始化退出按钮 */
  initLogout() {
    const btn = document.getElementById('logoutBtn');
    if (btn) {
      btn.addEventListener('click', (e) => {
        e.preventDefault();
        Auth.logout();
      });
    }
  },

  /** 通用页面初始化 */
  initPage() {
    this.initNavScroll();
    this.initNavUser();
    this.initLogout();
  }
};


// ─── URL Params ─────────────────────────────────────────

function getUrlParam(name) {
  const params = new URLSearchParams(window.location.search);
  return params.get(name);
}
