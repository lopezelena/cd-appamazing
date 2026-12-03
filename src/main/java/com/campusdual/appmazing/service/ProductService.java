package com.campusdual.appmazing.service;

import com.campusdual.appmazing.api.IProductService;
import com.campusdual.appmazing.model.Product;
import com.campusdual.appmazing.model.dao.ProductDao;
import com.campusdual.appmazing.model.dto.ProductDTO;
import com.campusdual.appmazing.model.dto.dtomapper.ProductMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service("ProductService")
@Lazy
public class ProductService implements IProductService {

    @Autowired
    private ProductDao productDao;


    @Override
    public ProductDTO queryProduct(ProductDTO productDTO) {
        Product product = ProductMapper.INSTANCE.toEntity(productDTO);
        Product productFounded = productDao.getReferenceById(product.getId());
        ProductDTO dto = ProductMapper.INSTANCE.toDTO(productFounded);
        return dto;
    }

    @Override
    public List<ProductDTO> queryAllProducts() {
        List<Product> allProducts = productDao.findAll();
        List<ProductDTO>dtoList= ProductMapper.INSTANCE.toDTOList(allProducts);
        return dtoList;
    }

    @Override
    public int insertProduct(ProductDTO productDTO) {
        Product product = ProductMapper.INSTANCE.toEntity(productDTO);
        productDao.saveAndFlush(product);
        int id = product.getId();
        return id;
    }

    @Override
    public int updateProduct(ProductDTO productDTO) {
        ProductDTO found = this.queryProduct(productDTO);

        if (productDTO.getName() != null && !Objects.equals(productDTO.getName(), found.getName())) {
            found.setName(productDTO.getName());
        }
        if (productDTO.getStock() != null && !Objects.equals(productDTO.getStock(), found.getStock())) {
            found.setStock(productDTO.getStock());
        }
        if (productDTO.getPrice() != null
                && (found.getPrice() == null || productDTO.getPrice().compareTo(found.getPrice()) != 0)) {
            found.setPrice(productDTO.getPrice());
        }
        if (productDTO.getActive() != null && !Objects.equals(productDTO.getActive(), found.getActive())) {
            found.setActive(productDTO.getActive());
        }
        if (productDTO.getDate_added() != null && !Objects.equals(productDTO.getDate_added(), found.getDate_added())) {
            found.setDate_added(productDTO.getDate_added());
        }

        return this.insertProduct(found);
    }

    @Override
    public int deleteProduct(ProductDTO productDTO) {
        int id = productDTO.getId();
        Product productToDelete = ProductMapper.INSTANCE.toEntity(productDTO);
        productDao.delete(productToDelete);
        return id;
    }
}
