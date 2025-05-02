// cart.js - สคริปต์สำหรับจัดการตะกร้าสินค้า

// อัปเดตจำนวนสินค้าในตะกร้า
function updateCartCount() {
    const cart = JSON.parse(localStorage.getItem('cart')) || [];
    const count = cart.reduce((total, item) => total + item.quantity, 0);
    document.getElementById('cart-count').textContent = count;
}

// โหลดตะกร้าสินค้าเมื่อโหลดหน้า
document.addEventListener('DOMContentLoaded', function() {
    updateCartCount();
});