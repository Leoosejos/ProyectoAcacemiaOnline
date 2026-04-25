document.addEventListener('DOMContentLoaded', function () {
    const loginError = document.querySelector('.login-error');
    if (loginError) setTimeout(() => loginError.style.opacity = '1', 100);

    document.querySelectorAll('[data-logout]').forEach(el => {
        el.addEventListener('click', function (e) {
            e.preventDefault();
            const f = document.createElement('form');
            f.method = 'POST';
            f.action = '/perform_logout';
            document.body.appendChild(f);
            f.submit();
        });
    });

    // User dropdown toggle
    const userDropdown = document.querySelector('.nav-user-dropdown');
    if (userDropdown) {
        userDropdown.querySelector('.nav-user-btn').addEventListener('click', function (e) {
            e.stopPropagation();
            userDropdown.classList.toggle('open');
        });
        document.addEventListener('click', function (e) {
            if (!userDropdown.contains(e.target)) userDropdown.classList.remove('open');
        });
    }

    // Dropdown multi-categoría
    const dropdown = document.getElementById('catDropdown');
    const dropBtn = document.getElementById('catDropdownBtn');
    const dropMenu = document.getElementById('catDropdownMenu');
    const dropLabel = document.getElementById('catDropdownLabel');
    const clearBtn = document.getElementById('catClearBtn');
    const emptyFilter = document.getElementById('emptyFilter');
    const emptyClear = document.getElementById('emptyFilterClear');
    const cursosGrid = document.getElementById('cursosGrid');
    const cursosCount = document.getElementById('cursosCount');
    const checks = document.querySelectorAll('.cat-check');
    const cards = cursosGrid ? cursosGrid.querySelectorAll('.curso-card') : [];

    function getSelected() {
        return [...checks].filter(c => c.checked).map(c => c.value);
    }

    function updateCount(visible, total) {
        if (!cursosCount) return;
        cursosCount.textContent = visible < total ? visible + ' de ' + total + ' cursos' : total + ' cursos';
    }

    function applyFilter() {
        const selected = getSelected();
        let visible = 0;

        cards.forEach(card => {
            const match = selected.length === 0 || selected.includes(card.dataset.cat);
            card.style.display = match ? '' : 'none';
            if (match) visible++;
        });

        // botón
        if (selected.length === 0) {
            dropLabel.textContent = 'Categoría';
            dropBtn.classList.remove('has-filter');
        } else {
            dropLabel.textContent = selected.length === 1 ? '1 categoría' : selected.length + ' categorías';
            dropBtn.classList.add('has-filter');
        }

        // estado vacío
        if (emptyFilter) emptyFilter.style.display = (visible === 0 && cards.length > 0) ? 'block' : 'none';
        if (cursosGrid) cursosGrid.style.display = visible === 0 ? 'none' : '';

        updateCount(visible, cards.length);
    }

    function clearFilter() {
        checks.forEach(c => c.checked = false);
        applyFilter();
    }

    if (dropBtn && dropdown) {
        dropBtn.addEventListener('click', function (e) {
            e.stopPropagation();
            dropdown.classList.toggle('open');
        });
        document.addEventListener('click', function (e) {
            if (!dropdown.contains(e.target)) dropdown.classList.remove('open');
        });
        dropMenu?.addEventListener('click', function (e) { e.stopPropagation(); });
    }

    checks.forEach(c => c.addEventListener('change', applyFilter));
    clearBtn?.addEventListener('click', clearFilter);
    emptyClear?.addEventListener('click', clearFilter);

    // Inicializar contador
    updateCount(cards.length, cards.length);
});