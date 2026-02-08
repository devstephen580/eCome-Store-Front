const ProductList = ({product}) => {
    return (
      <div className="row">
          {product.map((product) => (
            <div key={product.id} className="col-lg-4 col-md-6 col-sm-12 mb-4">
              <div className="card h-100">
                <img
                  src={product.imageUrl || "https://placehold.co/600x400/png"}
                  className="card-img-top"
                  alt={product.name}
                />
                <div className="card-body">
                  <h2 className="card-title">{product.name}</h2>
                  <p className="card-text">{product.description}</p>
                  <p className="card-text"><strong>${product.price}</strong></p>
                </div>
                <div className="card-footer">
                  <button className="btn btn-primary">Add to Cart</button>
                </div>
              </div>
            </div>
          ))}
      </div>
    );
}

export default ProductList