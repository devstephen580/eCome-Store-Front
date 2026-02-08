import { useEffect, useState } from "react";
import "./App.css";
import ProductList from "./productList";
import CategoryFilter from "./CategoryFilter";

function App() {
  const [product, setProducts] = useState([]);
  const [categories, setCategories] = useState([]);

  const [selectedCategory, setSelectedCategory] = useState("");
  const [searchTerm, setSearchTerm] = useState("");
  const [sortOrder, setSortOrder] = useState("asc");

  const handleSortOrderChange = (event) => {
    setSortOrder(event.target.value);
  };

  const handleCategoryChange = (categoryId) => {
    setSelectedCategory(categoryId ? Number(categoryId) : null);
  };

  //Might throw error in this const...
  const filteredProducts = product
    .filter((product) => {
      return (
        (selectedCategory ? product.category.id === selectedCategory : true) &&
        product.name.toLowerCase().includes(searchTerm.toLowerCase())
        // .filter(product => product.name.toLowerCase().includes(searchTerm.toLowerCase()))
      );
    })
    .sort((a, b) => {
      if (sortOrder === "asc") {
        return a.price - b.price;
      } else {
        return b.price - a.price;
      }
    });

  useEffect(() => {
    fetch("http://localhost:8080/api/products")
      .then((response) => response.json())
      .then((data) => setProducts(data));

    fetch("http://localhost:8080/api/category")
      .then((response) => response.json())
      .then((data) => setCategories(data));
  }, []);

  return (
    <div className="container text-center">
      <h1 className="my-4">Product catalogue</h1>

      <div className="row align-items-center mb-4">
        <div className="col-md-3 col-sm-12 mb-2">
          <CategoryFilter
            categories={categories}
            onSelect={handleCategoryChange}
          />
        </div>

        <div className="col-md-5 col-sm-12 mb-2">
          <input
            type="text"
            className="form-control"
            placeholder="Search for products"
            value={searchTerm}
            onChange={(e) => setSearchTerm(e.target.value)}
          />
        </div>
        <div className="col-md-4 col-sm-12 mb-2">
          <select className="form-select" onChange={handleSortOrderChange}>
            <option value="">Select Sort Order</option>
            <option value="asc">Sort by price: Low to high</option>
            <option value="desc">Sort by price: High to low</option>
          </select>
        </div>
      </div>
      {filteredProducts.length ? (
        <ProductList product={filteredProducts} />
      ) : (
        <div>
          <p>No products found</p>
        </div>
      )}
      {/* {product.length ? (
          //Display products
          <div>
            <ProductList products={product} />
          </div>
        ) : (
          <p>No products found</p>
        )} */}
    </div>
  );
}

export default App;
