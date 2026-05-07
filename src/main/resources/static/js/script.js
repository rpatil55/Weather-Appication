document.addEventListener('DOMContentLoaded', () => {
    // Set current date
    const dateElement = document.getElementById('current-date');
    if (dateElement) {
        const options = { weekday: 'long', year: 'numeric', month: 'long', day: 'numeric' };
        dateElement.textContent = new Date().toLocaleDateString('en-US', options);
    }

    // Add search bar animation on focus
    const searchInput = document.querySelector('.search-bar input');
    const searchBar = document.querySelector('.search-bar');
    
    if (searchInput && searchBar) {
        searchInput.addEventListener('focus', () => {
            searchBar.style.boxShadow = '0 0 20px rgba(255, 255, 255, 0.4)';
        });
        
        searchInput.addEventListener('blur', () => {
            searchBar.style.boxShadow = '0 8px 32px 0 rgba(0, 0, 0, 0.3)';
        });
    }

    // Optional: Auto-submit search when pressing Enter (default behavior)
});
