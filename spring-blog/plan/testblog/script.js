/* =============================================
   Demo Blog Detail Page – 交互脚本
   ============================================= */

document.addEventListener('DOMContentLoaded', () => {
    /* -----------------------------------------
       1. 深色 / 浅色主题切换
       ----------------------------------------- */
    const html = document.documentElement;
    const toggleBtn = document.getElementById('themeToggle');

    // 读取本地存储的主题偏好
    const savedScheme = localStorage.getItem('demo-color-scheme');
    if (savedScheme) {
        html.setAttribute('data-scheme', savedScheme);
    } else {
        // 跟随系统偏好
        const prefersDark = window.matchMedia('(prefers-color-scheme: dark)').matches;
        html.setAttribute('data-scheme', prefersDark ? 'dark' : 'light');
    }

    toggleBtn?.addEventListener('click', () => {
        const current = html.getAttribute('data-scheme');
        const next = current === 'dark' ? 'light' : 'dark';
        html.setAttribute('data-scheme', next);
        localStorage.setItem('demo-color-scheme', next);
    });

    /* -----------------------------------------
       2. 复制链接按钮
       ----------------------------------------- */
    const shareBtn = document.getElementById('shareBtn');
    shareBtn?.addEventListener('click', () => {
        const url = window.location.href;
        navigator.clipboard.writeText(url).then(() => {
            shareBtn.textContent = '已复制！';
            shareBtn.classList.add('copied');
            setTimeout(() => {
                shareBtn.textContent = 'Copy link';
                shareBtn.classList.remove('copied');
            }, 2000);
        }).catch(() => {
            // Fallback: 选中文本
            const textarea = document.createElement('textarea');
            textarea.value = url;
            document.body.appendChild(textarea);
            textarea.select();
            document.execCommand('copy');
            document.body.removeChild(textarea);
            shareBtn.textContent = '已复制！';
            shareBtn.classList.add('copied');
            setTimeout(() => {
                shareBtn.textContent = 'Copy link';
                shareBtn.classList.remove('copied');
            }, 2000);
        });
    });

    /* -----------------------------------------
       3. 滚动时 Hero 内容轻微视差效果
       ----------------------------------------- */
    const hero = document.querySelector('.article-hero');
    const heroBody = document.querySelector('.hero-body');
    const heroIcon = document.querySelector('.hero-icon');

    if (hero && heroBody) {
        let ticking = false;

        window.addEventListener('scroll', () => {
            if (!ticking) {
                requestAnimationFrame(() => {
                    const scrollY = window.scrollY;
                    const heroHeight = hero.offsetHeight;

                    if (scrollY < heroHeight) {
                        const progress = scrollY / heroHeight;
                        // 标题和内容轻微上移 + 淡出
                        heroBody.style.opacity = Math.max(0, 1 - progress * 1.2);
                        heroBody.style.transform = `translateY(-${progress * 30}px)`;
                        // 图标轻微上移
                        if (heroIcon) {
                            heroIcon.style.opacity = Math.max(0, 1 - progress * 1.5);
                            heroIcon.style.transform = `translateY(-${progress * 20}px)`;
                        }
                    }

                    ticking = false;
                });
                ticking = true;
            }
        }, { passive: true });
    }

    /* -----------------------------------------
       4. 正文标题滚动进入动画
       ----------------------------------------- */
    const headings = document.querySelectorAll('.article-content h2');

    if (headings.length > 0 && 'IntersectionObserver' in window) {
        // 先隐藏
        headings.forEach(h => {
            h.style.opacity = '0';
            h.style.transform = 'translateY(20px)';
            h.style.transition = 'opacity 0.6s ease, transform 0.6s ease';
        });

        const observer = new IntersectionObserver((entries) => {
            entries.forEach(entry => {
                if (entry.isIntersecting) {
                    entry.target.style.opacity = '1';
                    entry.target.style.transform = 'translateY(0)';
                    observer.unobserve(entry.target);
                }
            });
        }, { threshold: 0.2 });

        headings.forEach(h => observer.observe(h));
    }
});
