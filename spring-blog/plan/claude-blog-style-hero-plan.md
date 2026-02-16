# 博客详情页 Hero 介绍区 + 滚动过渡 —— 借鉴 Claude Blog 设计方案

> **目标**：为 Hugo Stack 主题的文章详情页（`single.html`）打造类似 Claude Blog 的沉浸式阅读体验 —— 页面顶部是占满视口的 **Hero 介绍区**，随着滚动自然过渡进入文章正文。

---

## 一、Claude Blog 实际设计分析（基于截图）

### 1.1 Hero 首页（第一屏）

截图中观察到的精确布局：

```
┌───────────────────────────────────────────────────────────┐
│ ✦Claude    Meet Claude  Platform  Solutions  Pricing  ... │ ← 导航栏（暗色背景）
├───────────────────────────────────────────────────────────┤
│ Blog / How enterprises are building...    Explore here ▾  │ ← 面包屑 + 右侧折叠导航
├───────────────────────────────────────────────────────────┤
│                                                           │
│              ┌─────────────┐                              │
│              │  🌐 图标     │  ← 分类特色图标               │
│              │  粉色圆角方块 │    (居中, ~150px)             │
│              └─────────────┘                              │
│                                                           │
│  ┌─────────────────────────────┐  ┌────────────────────┐  │
│  │                             │  │ ◎ Category         │  │
│  │  How enterprises            │  │   Enterprise AI    │  │
│  │  are building               │  │                    │  │
│  │  AI agents in 2026          │  │ ◻ Date             │  │
│  │                             │  │   December 9, 2025 │  │
│  │  ← 超大标题，左对齐          │  │                    │  │
│  │    serif/sans 粗体           │  │ ◎ Reading time     │  │
│  │                             │  │   5 min            │  │
│  │  How are organizations      │  │                    │  │
│  │  deploying AI agents        │  │ ↗ Share            │  │
│  │  today—and what's in        │  │   Copy link        │  │
│  │  store for tomorrow?...     │  │                    │  │
│  │  ← 描述文字，较浅色          │  └────────────────────┘  │
│  └─────────────────────────────┘   ↑ 右侧元信息面板        │
│               ↑ 左侧主内容区                               │
│                                                           │
│            背景：暖黑色（~#1B1B18）                         │
│            文字：奶白色（~#F5F0E8）                         │
└───────────────────────────────────────────────────────────┘
```

### 1.2 正文内容页（第二屏及以下）

```
┌───────────────────────────────────────────────────────────┐
│ ✦Claude    Meet Claude  Platform  Solutions  Pricing  ... │ ← 导航栏吸顶
├───────────────────────────────────────────────────────────┤
│ Blog / How enterprises are building...    Explore here ▾  │ ← 面包屑吸顶
├───────────────────────────────────────────────────────────┤
│                                                           │
│         正文段落（奶白色文字，~720px 窄栏，居中）            │
│         The findings show a clear pattern:                │
│         organizations are shifting from simple...         │
│                                                           │
│         ██ What the data shows ██                         │
│         ← H2 标题：大号粗体 serif 字体                     │
│                                                           │
│         More than half of organizations (57%)             │
│         now deploy agents for multi-stage...              │
│         ← 正文：较小字号，宽松行高(~1.7)                   │
│                                                           │
│         Coding leads adoption. Nearly 90% of              │
│         organizations use AI to assist with...            │
│                                                           │
│         ← 段落间距较大，增强可读性                          │
│                                                           │
│         背景：暖黑色持续（无白色区域转换）                    │
│         文字：奶白/灰白色                                  │
└───────────────────────────────────────────────────────────┘
```

### 1.3 核心设计特征总结

| 特征 | Claude Blog 实际表现 | 方案适配 |
|------|---------------------|----------|
| **整体背景** | 暖黑色（`~#1B1B18`），Hero 和正文**统一暗色**，无白色过渡 | 文章详情页采用独立暗色主题 |
| **标题对齐** | **左对齐**，非居中 | 修正为左对齐 |
| **布局结构** | **两栏布局**：左侧标题+描述，右侧元信息卡片 | 使用 `flex` / `grid` 两栏 |
| **分类图标** | 居中的粉色圆角方块（`border-radius: ~20px`），内嵌 SVG 插图 | 用文章特色图片作为居中图标 |
| **元信息面板** | 右侧垂直排列，每项包含小图标 + 灰色标签 + 白色值 | 独立 sidebar 组件 |
| **文字颜色** | 标题奶白 `~#F5F0E8`，正文稍暗 `~#CCCCBB`，描述更浅 `~#999988` | CSS 变量分层 |
| **标题字体** | 大号 serif 或粗体 sans，`clamp(2rem, 4.5vw, 3.25rem)` | 使用 system serif 或引入 |
| **正文排版** | 窄栏 `~720px`，行高 `~1.7`，段间距大 | `max-width: 720px; margin: 0 auto` |
| **导航栏** | 暗色吸顶，`position: sticky` | 保持现有 sidebar 导航 |
| **面包屑** | 白色/灰色文字，吸顶在导航栏下方 | 新增面包屑组件 |
| **无视差滚动** | Hero 和正文平滑连接，**无淡出/视差效果** | 简化 JS，去掉视差 |

---

## 二、当前项目结构

### 关键文件

| 文件 | 作用 | 修改程度 |
|------|------|----------|
| [single.html](file:///d:/Hugo/dev/layouts/_default/single.html) | 文章页主模板 | 🟡 中等 |
| [article.html](file:///d:/Hugo/dev/themes/hugo-theme-stack/layouts/partials/article/article.html) | 文章组件 | ⚪ 不改（override） |
| [header.html](file:///d:/Hugo/dev/themes/hugo-theme-stack/layouts/partials/article/components/header.html) | 文章 header | 🔴 创建 override |
| [details.html](file:///d:/Hugo/dev/layouts/partials/article/components/details.html) | 分类/标题/时间 | � 重构 |
| [custom.scss](file:///d:/Hugo/dev/assets/scss/custom.scss) | 自定义样式 | 🔴 追加样式 |

### 现有设计系统

- 字体：Inter（Google Fonts）
- 亮色 `#F7F7F5` / 暗色 `#191919`
- Notion 风格毛玻璃卡片
- 圆角 `--card-border-radius: 15px`

---

## 三、实施方案（5 个 Phase）

### Phase 1：Hero 区块 HTML

#### [NEW] `layouts/partials/article/components/hero.html`

```html
<section class="article-hero">
  <!-- 面包屑导航 -->
  <nav class="article-hero__breadcrumb">
    <a href="{{ .Site.BaseURL }}">首页</a>
    <span class="sep">/</span>
    {{ range .GetTerms "categories" }}
      <a href="{{ .RelPermalink }}">{{ .LinkTitle }}</a>
      <span class="sep">/</span>
    {{ end }}
    <span class="current">{{ .Title }}</span>
  </nav>

  <!-- 分类特色图标（用文章封面图作为圆角图标） -->
  {{ $image := partialCached "helper/image" (dict "Context" . "Type" "article") .RelPermalink "article" }}
  {{ if $image.exists }}
  <div class="article-hero__icon">
    {{ if $image.resource }}
      <img src="{{ $image.resource.RelPermalink }}" alt="" />
    {{ else }}
      <img src="{{ $image.permalink }}" alt="" />
    {{ end }}
  </div>
  {{ end }}

  <!-- 主体：两栏布局 -->
  <div class="article-hero__body">
    <!-- 左栏：标题 + 描述 -->
    <div class="article-hero__main">
      <h1 class="article-hero__title">{{ .Title }}</h1>

      {{ with .Params.description }}
      <p class="article-hero__desc">{{ . }}</p>
      {{ end }}
    </div>

    <!-- 右栏：元信息面板 -->
    <aside class="article-hero__sidebar">
      <!-- 分类 -->
      {{ if .Params.categories }}
      <div class="meta-block">
        <span class="meta-label">
          {{ partial "helper/icon" "categories" }}
          Category
        </span>
        <span class="meta-value">
          {{ range (.GetTerms "categories") }}
            <a href="{{ .RelPermalink }}">{{ .LinkTitle }}</a>
          {{ end }}
        </span>
      </div>
      {{ end }}

      <!-- 日期 -->
      {{ if not .Date.IsZero }}
      <div class="meta-block">
        <span class="meta-label">
          {{ partial "helper/icon" "date" }}
          Date
        </span>
        <span class="meta-value">
          <time datetime='{{ .Date.Format "2006-01-02" }}'>
            {{ .Date | time.Format (or .Site.Params.dateFormat.published "January 2, 2006") }}
          </time>
        </span>
      </div>
      {{ end }}

      <!-- 阅读时间 -->
      {{ if .Site.Params.article.readingTime }}
      <div class="meta-block">
        <span class="meta-label">
          {{ partial "helper/icon" "clock" }}
          Reading time
        </span>
        <span class="meta-value">{{ .ReadingTime }} min</span>
      </div>
      {{ end }}

      <!-- 分享 -->
      <div class="meta-block">
        <span class="meta-label">
          {{ partial "helper/icon" "link" }}
          Share
        </span>
        <span class="meta-value">
          <button class="share-link-btn" data-url="{{ .Permalink }}">
            Copy link
          </button>
        </span>
      </div>
    </aside>
  </div>
</section>
```

### Phase 2：修改文章页模板

#### [MODIFY] `layouts/_default/single.html`

在 `{{ define "main" }}` 中先渲染 Hero：

```diff
 {{ define "main" }}
+  {{ partial "article/components/hero" . }}
   {{ partial "article/article.html" . }}
   ...
 {{ end }}
```

#### [NEW] `layouts/partials/article/article.html`（override 主题）

跳过原始 header（已由 Hero 替代），保留 content + footer：

```html
<article class="{{ if .Params.image }}has-image {{ end }}main-article">
    {{/* Hero 已替代 header，不再重复 */}}
    {{ partial "article/components/content" . }}
    {{ partial "article/components/footer" . }}
    {{ if or .Params.math .Site.Params.article.math }}
        {{ partialCached "article/components/math.html" . }}
    {{ end }}
</article>
```

### Phase 3：SCSS 样式（核心）

#### [MODIFY] `assets/scss/custom.scss` — 在文件末尾追加

```scss
/* =========================================
   Article Hero Section (Claude Blog Style)
   ========================================= */

/* --- 暖色暗色主题变量 --- */
.article-hero {
  --hero-bg: #1B1B18;
  --hero-text-primary: #F5F0E8;      /* 标题 - 奶白 */
  --hero-text-secondary: #A8A496;     /* 描述 - 暖灰 */
  --hero-text-muted: #75736A;         /* 标签 - 深灰 */
  --hero-accent: var(--accent-color);
  --hero-divider: rgba(245, 240, 232, 0.1);
}

:root[data-scheme="dark"] .article-hero {
  --hero-bg: #111110;
}

.article-hero {
  background: var(--hero-bg);
  min-height: 85vh;
  display: flex;
  flex-direction: column;
  padding: 0 clamp(2rem, 6vw, 8rem);
  padding-bottom: 5rem;
  color: var(--hero-text-primary);
}

/* 面包屑 */
.article-hero__breadcrumb {
  padding: 1rem 0;
  font-size: 0.8rem;
  color: var(--hero-text-muted);
  border-bottom: 1px solid var(--hero-divider);
  margin-bottom: 3rem;
  a {
    color: var(--hero-text-muted);
    &:first-child { font-weight: 600; color: var(--hero-text-secondary); }
    &:hover { color: var(--hero-text-primary); }
  }
  .sep { margin: 0 0.5rem; opacity: 0.4; }
  .current { opacity: 0.5; font-size: 0.75rem; }
}

/* 分类特色图标 */
.article-hero__icon {
  display: flex;
  justify-content: center;
  margin-bottom: 2.5rem;
  img {
    width: 120px; height: 120px;
    border-radius: 22px;
    object-fit: cover;
    background: rgba(200, 150, 160, 0.25);  /* 粉色半透底色 */
    padding: 0;
  }
}

/* 两栏主体 */
.article-hero__body {
  display: grid;
  grid-template-columns: 1fr 220px;
  gap: 3rem;
  align-items: start;
  flex: 1;
  @media (max-width: 768px) {
    grid-template-columns: 1fr;
    gap: 2rem;
  }
}

/* 左栏：标题 + 描述 */
.article-hero__title {
  font-size: clamp(2rem, 4.5vw, 3.25rem);
  font-weight: 700;
  line-height: 1.15;
  letter-spacing: -0.02em;
  color: var(--hero-text-primary);
  margin-bottom: 1.5rem;
}

.article-hero__desc {
  font-size: clamp(1rem, 1.8vw, 1.15rem);
  line-height: 1.65;
  color: var(--hero-text-secondary);
  max-width: 580px;
}

/* 右栏：元信息面板 */
.article-hero__sidebar {
  display: flex;
  flex-direction: column;
  gap: 1.25rem;
  padding-top: 0.5rem;
  @media (max-width: 768px) {
    flex-direction: row; flex-wrap: wrap; gap: 1rem 2rem;
  }
}

.meta-block {
  display: flex;
  flex-direction: column;
  gap: 0.25rem;
  .meta-label {
    display: flex; align-items: center; gap: 0.4rem;
    font-size: 0.75rem;
    color: var(--hero-text-muted);
    text-transform: capitalize;
    svg { width: 14px; height: 14px; opacity: 0.6; }
  }
  .meta-value {
    font-size: 0.9rem;
    font-weight: 600;
    color: var(--hero-text-primary);
    a { color: inherit; &:hover { text-decoration: underline; } }
  }
  .share-link-btn {
    background: none; border: none; cursor: pointer;
    color: var(--hero-text-primary); font-weight: 600;
    font-size: 0.9rem; padding: 0; font-family: inherit;
    &:hover { color: var(--hero-accent); }
    transition: color 0.3s ease;
  }
}

/* --- 正文区域过渡 --- */
.article-page .main-article {
  background: var(--main-bg-color);
  position: relative;
  z-index: 5;
  .article-content {
    max-width: 720px;
    margin: 0 auto;
    line-height: 1.75;
    padding-top: 2rem;
  }
}

/* 当存在 Hero 时，正文区域顶部的圆角过渡 */
.article-hero + .main-article {
  margin-top: -2rem;
  padding-top: 3rem;
  border-radius: 20px 20px 0 0;
  box-shadow: 0 -4px 20px rgba(0,0,0,0.1);
}

/* 响应式 */
@media (max-width: 768px) {
  .article-hero {
    min-height: 65vh;
    padding: 0 1.25rem;
    padding-bottom: 3rem;
  }
  .article-hero__icon img { width: 90px; height: 90px; border-radius: 18px; }
  .article-hero__title { font-size: clamp(1.6rem, 6vw, 2.25rem); }
}
```

### Phase 4：JavaScript 交互

#### [NEW] `static/js/article-hero.js`

```javascript
document.addEventListener('DOMContentLoaded', () => {
  // 复制链接功能
  document.querySelector('.share-link-btn')?.addEventListener('click', (e) => {
    const url = e.currentTarget.dataset.url;
    navigator.clipboard.writeText(url).then(() => {
      const btn = e.currentTarget;
      const original = btn.textContent;
      btn.textContent = '已复制！';
      setTimeout(() => { btn.textContent = original; }, 2000);
    });
  });
});
```

> [!NOTE]
> 从截图分析，Claude Blog **没有使用视差/淡出效果**，Hero 和正文之间是自然的滚动过渡，因此 JS 保持最简单的复制链接功能即可。

### Phase 5：脚本引入

#### [MODIFY] `layouts/_default/single.html` 或 `baseof.html`

在页面底部引入 JS：

```html
{{ if .IsPage }}
<script src="/js/article-hero.js" defer></script>
{{ end }}
```

---

## 四、文件变更清单

| 操作 | 文件路径 | 说明 |
|------|----------|------|
| ✨ 新建 | `layouts/partials/article/components/hero.html` | Hero 介绍区 HTML |
| ✨ 新建 | `layouts/partials/article/article.html` | Override 主题，跳过旧 header |
| ✏️ 修改 | `layouts/_default/single.html` | 引入 Hero + JS |
| ✏️ 修改 | `assets/scss/custom.scss` | 追加 Hero 暗色主题样式 |
| ✨ 新建 | `static/js/article-hero.js` | 复制链接交互 |

---

## 五、关键设计决策

> [!IMPORTANT]
> **暗色 Hero vs 现有 Notion 风格**：Claude Blog 从头到脚都是暗色背景。本方案仅将 **Hero 区域** 设为暗色（`#1B1B18`），正文部分保留现有亮色/暗色模式（通过圆角卡片抬起效果过渡），这样不会破坏现有全站风格。如果你更偏好整页暗色，可在实施时调整。

> [!WARNING]
> 所有修改仅在 `layouts/` 和 `assets/scss/` 用户层覆盖，**不修改 `themes/` 目录**。

---

## 六、验证方案

### 构建验证

```bash
cd d:\Hugo\dev
hugo --gc --minify    # 确认无模板语法错误
hugo server -D --port 1313    # 本地预览
```

### 手动验证

1. 打开任意文章详情页 → 确认首屏展示暗色 Hero 区域
2. 确认标题 **左对齐**，元信息面板在 **右侧垂直排列**
3. 确认分类图标（封面图）在标题上方 **居中** 显示，圆角方形
4. 向下滚动 → 确认正文区域自然承接（圆角卡片过渡）
5. 切换深色/浅色模式 → 确认 Hero 暗色不受影响、正文区域正确切换
6. 手机端测试 → 两栏变一栏，元信息水平排列
7. 点击 "Copy link" → 确认剪贴板功能正常
8. 检查首页列表 → 确认 Hero 样式不会泄漏到非详情页
