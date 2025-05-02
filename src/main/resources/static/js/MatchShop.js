import React, { useState, useEffect } from 'react';
import { ShoppingCart, Minus, Plus, Check } from 'lucide-react';
import './matcha-shop-styles.css';

// ส่วนจำลองข้อมูลจาก Backend API
const fetchProducts = async () => {
  // ในสถานการณ์จริง นี่จะเป็นการดึงข้อมูลจาก API
  // เช่น fetch('http://localhost:8080/api/products')
  return [
    {
      id: 1,
      name: 'Pure Matcha',
      description: 'Matcha + Water',
      price: 55,
      category: 'พรีเมียม',
      image: 'https://i.ibb.co/GHKNJnY/pure-matcha.jpg',
    },
    {
      id: 2,
      name: 'Milk Fritters',
      description: 'Crispy Snack',
      price: 45,
      category: 'ของทานเล่น',
      image: 'https://i.ibb.co/sHmfPCt/milk-fritters.jpg',
    },
    {
      id: 3,
      name: 'Matcha Latte',
      description: 'Matcha + Milk',
      price: 65,
      category: 'เครื่องดื่ม',
      image: 'https://i.ibb.co/QdX7ZhL/matcha-latte.jpg',
    },
    {
      id: 4,
      name: 'Salted Velvet Matcha',
      description: 'Matcha + Cream + Sea Salt',
      price: 75,
      category: 'พรีเมียม',
      image: 'https://i.ibb.co/LdHBvYy/salted-velvet.jpg',
    },
    {
      id: 5,
      name: 'Nutty Matcha',
      description: 'Matcha + Almond Milk + Walnut',
      price: 75,
      category: 'พรีเมียม',
      image: 'https://i.ibb.co/6BJyryj/nutty-matcha.jpg',
    },
    {
      id: 6,
      name: 'Coconut Matcha',
      description: 'Matcha + Coconut Milk',
      price: 75,
      category: 'พรีเมียม',
      image: 'https://i.ibb.co/qyPVW3s/coconut-matcha.jpg',
    },
  ];
};

// ส่วนจำลองการสั่งซื้อไปยัง Backend API
const placeOrder = async (order) => {
  // ในสถานการณ์จริง นี่จะเป็นการส่งข้อมูลไปยัง API
  // เช่น fetch('http://localhost:8080/api/orders', { 
  //   method: 'POST', 
  //   headers: { 'Content-Type': 'application/json' },
  //   body: JSON.stringify(order)
  // })
  console.log('Order placed:', order);
  return { success: true };
};

// Component: Logo ของร้าน
const Logo = () => {
  return (
    <div className="logo">Laybit</div>
  );
};

// Component: Header ด้านบนของเว็บไซต์
const Header = ({ cartItems, setPage }) => {
  const cartCount = cartItems.reduce((total, item) => total + item.quantity, 0);
  
  return (
    <header className="header">
      <Logo />
      <div 
        className="cart-icon" 
        onClick={() => cartCount > 0 && setPage('checkout')}
      >
        <ShoppingCart size={24} />
        {cartCount > 0 && <span>{cartCount}</span>}
      </div>
    </header>
  );
};

// Component: หน้าแสดงรายการสินค้า
const ProductsPage = ({ products, addToCart, setPage }) => {
  const [selectedCategory, setSelectedCategory] = useState(null);
  const [selectedPriceRange, setSelectedPriceRange] = useState(null);
  
  const filteredProducts = products.filter(product => {
    if (selectedCategory && product.category !== selectedCategory) return false;
    if (selectedPriceRange === 'low' && product.price > 60) return false;
    if (selectedPriceRange === 'high' && product.price <= 60) return false;
    return true;
  });
  
  const categories = Array.from(new Set(products.map(p => p.category)));
  
  return (
    <div className="container">
      <h1 className="page-title">MENU</h1>
      
      <div className="filter-section">
        <div>
          <button 
            className={`filter-button ${!selectedCategory ? 'active' : ''}`}
            onClick={() => setSelectedCategory(null)}
          >
            ทั้งหมด
          </button>
          {categories.map(cat => (
            <button 
              key={cat}
              className={`filter-button ${selectedCategory === cat ? 'active' : ''}`}
              onClick={() => setSelectedCategory(cat)}
            >
              {cat}
            </button>
          ))}
        </div>
        
        <div>
          <button 
            className={`filter-button ${!selectedPriceRange ? 'active' : ''}`}
            onClick={() => setSelectedPriceRange(null)}
          >
            ทุกราคา
          </button>
          <button 
            className={`filter-button ${selectedPriceRange === 'low' ? 'active' : ''}`}
            onClick={() => setSelectedPriceRange('low')}
          >
            ต่ำกว่า 60 บาท
          </button>
          <button 
            className={`filter-button ${selectedPriceRange === 'high' ? 'active' : ''}`}
            onClick={() => setSelectedPriceRange('high')}
          >
            60 บาทขึ้นไป
          </button>
        </div>
      </div>
      
      <div className="product-grid">
        {filteredProducts.map(product => (
          <ProductCard 
            key={product.id} 
            product={product} 
            addToCart={addToCart} 
          />
        ))}
      </div>
    </div>
  );
};

// Component: กล่องแสดงสินค้าแต่ละรายการ
const ProductCard = ({ product, addToCart }) => {
  const [quantity, setQuantity] = useState(0);
  
  const increaseQuantity = () => setQuantity(q => q + 1);
  const decreaseQuantity = () => setQuantity(q => Math.max(0, q - 1));
  
  const handleAddToCart = () => {
    if (quantity > 0) {
      addToCart({
        ...product,
        quantity,
      });
      setQuantity(0);
    }
  };
  
  return (
    <div className="product-card">
      <img 
        src={product.image || 'https://via.placeholder.com/150'} 
        alt={product.name} 
        className="product-image" 
      />
      <div className="product-info">
        <h2 className="product-title">{product.name}</h2>
        <p className="product-description">{product.description}</p>
        <p className="product-price">{product.price} บาท</p>
        
        <div className="quantity-control">
          <button 
            className="quantity-button" 
            onClick={decreaseQuantity}
          >
            <Minus size={16} />
          </button>
          <span className="quantity">{quantity}</span>
          <button 
            className="quantity-button" 
            onClick={increaseQuantity}
          >
            <Plus size={16} />
          </button>
        </div>
        
        {quantity > 0 && (
          <button 
            className="add-button" 
            onClick={handleAddToCart}
          >
            เพิ่มลงตะกร้า
          </button>
        )}
      </div>
    </div>
  );
};

// Component: หน้าตะกร้าสินค้า
const CheckoutPage = ({ cartItems, setPage, clearCart }) => {
  const totalPrice = cartItems.reduce(
    (total, item) => total + (item.price * item.quantity), 
    0
  );
  
  const handleCheckout = async () => {
    // สร้างข้อมูลการสั่งซื้อในรูปแบบที่ Backend ต้องการ
    const order = {
      customerName: 'ลูกค้า',
      customerEmail: 'customer@example.com',
      orderDetails: cartItems.map(item => ({
        product: { id: item.id },
        quantity: item.quantity,
        price: item.price
      }))
    };
    
    try {
      const result = await placeOrder(order);
      if (result.success) {
        clearCart();
        setPage('confirmation');
      }
    } catch (error) {
      console.error('Error placing order:', error);
      alert('เกิดข้อผิดพลาดในการสั่งซื้อ กรุณาลองใหม่อีกครั้ง');
    }
  };
  
  return (
    <div className="container">
      <h1 className="page-title">Checkout</h1>
      
      <div className="checkout-container">
        {cartItems.map(item => (
          <div key={item.id} className="checkout-item">
            <div>
              <h3>{item.name}</h3>
              <p>{item.quantity} x {item.price} บาท</p>
            </div>
            <div>{item.quantity * item.price} บาท</div>
          </div>
        ))}
      </div>
      
      <div className="total-price">Total price: {totalPrice} บาท</div>
      
      <div className="payment-options">
        <button className="payment-options-title">Payment options ▼</button>
      </div>
      
      <button 
        className="checkout-button" 
        onClick={handleCheckout}
      >
        Place an order
      </button>
    </div>
  );
};

// Component: หน้ายืนยันการสั่งซื้อ
const ConfirmationPage = ({ setPage }) => {
  return (
    <div className="container">
      <div className="confirmation-container">
        <div className="confirmation-icon">
          <Check size={40} />
        </div>
        <h1 className="confirmation-text">Payment completed</h1>
        <p className="confirmation-subtext">Thank You</p>
        <button 
          className="back-button" 
          onClick={() => setPage('products')}
        >
          Back to Home
        </button>
      </div>
    </div>
  );
};

// Component: หน้าแสดงสินค้าแนะนำ (Recommendation)
const RecommendationPage = ({ products, setPage }) => {
  // เช็คว่ามีข้อมูลสินค้าหรือไม่
  if (!products || products.length === 0) {
    return (
      <div className="container">
        <h1 className="page-title">Reccommendation</h1>
        <div className="loading-message">
          <p>กำลังโหลดข้อมูล...</p>
          <button 
            className="checkout-button" 
            onClick={() => setPage('products')}
          >
            MENU
          </button>
        </div>
      </div>
    );
  }
  
  // ในที่นี้เราจะแสดงสินค้าที่มีราคาสูงสุด 1 รายการเป็นสินค้าแนะนำ
  const recommendedProduct = [...products].sort((a, b) => b.price - a.price)[0];
  
  return (
    <div className="container">
      <h1 className="page-title">Reccommendation</h1>
      
      <div className="recommendation-container">
        <div className="product-showcase">
          <div className="product-detail">
            <h2 className="product-name-large">{recommendedProduct.name}</h2>
            <p className="product-description-large">{recommendedProduct.description}</p>
            <p className="product-price-large">{recommendedProduct.price} บาท</p>
          </div>
          
          <img 
            src={recommendedProduct.image || 'https://via.placeholder.com/400'} 
            alt={recommendedProduct.name}
            className="product-image-large"
          />
        </div>
        
        <button 
          className="checkout-button" 
          onClick={() => setPage('products')}
        >
          MENU
        </button>
      </div>
    </div>
  );
};

// Main App Component
const MatchaShopApp = () => {
  const [products, setProducts] = useState([]);
  const [cartItems, setCartItems] = useState([]);
  const [page, setPage] = useState('recommendation'); // 'recommendation', 'products', 'checkout', 'confirmation'
  
  // โหลดข้อมูลสินค้าเมื่อแอพเริ่มทำงาน
  useEffect(() => {
    const loadProducts = async () => {
      try {
        const data = await fetchProducts();
        setProducts(data);
      } catch (error) {
        console.error('Error loading products:', error);
      }
    };
    
    loadProducts();
  }, []);
  
  // เพิ่มสินค้าลงในตะกร้า
  const addToCart = (product) => {
    setCartItems(prevItems => {
      const existingItem = prevItems.find(item => item.id === product.id);
      
      if (existingItem) {
        return prevItems.map(item => 
          item.id === product.id 
            ? { ...item, quantity: item.quantity + product.quantity }
            : item
        );
      } else {
        return [...prevItems, product];
      }
    });
  };
  
  // ล้างตะกร้า
  const clearCart = () => {
    setCartItems([]);
  };
  
  // เลือกหน้าที่จะแสดง
  const renderPage = () => {
    switch (page) {
      case 'recommendation':
        return <RecommendationPage products={products} setPage={setPage} />;
      case 'products':
        return <ProductsPage products={products} addToCart={addToCart} setPage={setPage} />;
      case 'checkout':
        return <CheckoutPage cartItems={cartItems} setPage={setPage} clearCart={clearCart} />;
      case 'confirmation':
        return <ConfirmationPage setPage={setPage} />;
      default:
        return <ProductsPage products={products} addToCart={addToCart} setPage={setPage} />;
    }
  };
  
  return (
    <div>
      <Header cartItems={cartItems} setPage={setPage} />
      {renderPage()}
    </div>
  );
};

export default MatchaShopApp;