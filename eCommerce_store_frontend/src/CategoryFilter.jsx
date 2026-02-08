const CategoryFilter = ({categories, onSelect}) => {
    return (
      <>
        <select
          className="form-select"
          onChange={(e) => onSelect(e.target.value)}
        >
          <option value={categories}>All Category</option>
          {categories.map(category => (
            <option key={category.id} value={category.id}>
              {category.name}
            </option>
          ))}
        </select>
      </>
    );
}

export default CategoryFilter;