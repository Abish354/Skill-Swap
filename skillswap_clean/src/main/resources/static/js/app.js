// SkillSwap App JS
document.addEventListener('DOMContentLoaded', function() {
    // Auto-dismiss alerts after 5 seconds
    document.querySelectorAll('.alert.alert-dismissible').forEach(function(alert) {
        setTimeout(function() {
            try { new bootstrap.Alert(alert).close(); } catch(e) {}
        }, 5000);
    });

    // Confirm skill deletion
    document.querySelectorAll('form[action*="/delete"]').forEach(function(form) {
        form.addEventListener('submit', function(e) {
            if (!confirm('Remove this skill?')) e.preventDefault();
        });
    });

    // Active nav link
    var path = window.location.pathname;
    document.querySelectorAll('.nav-link').forEach(function(link) {
        var href = link.getAttribute('href');
        if (href && href !== '/' && path.startsWith(href)) link.classList.add('active');
    });
});
