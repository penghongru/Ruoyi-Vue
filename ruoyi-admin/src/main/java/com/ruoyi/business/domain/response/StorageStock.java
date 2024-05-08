package com.ruoyi.business.domain.response;

import com.ruoyi.business.domain.Company;
import com.ruoyi.business.domain.Product;
import com.ruoyi.business.utils.impl.IWrapper;
import io.swagger.annotations.ApiModel;

import java.util.List;
import java.util.Map;

@ApiModel("仓储库存模型")
public class StorageStock extends Company implements IWrapper<Company> {

    public StorageStock() {
    }

    public StorageStock(Company company) {
        this.copySource(company);
    }

    private List<ProductStock> productStocks;

    public List<ProductStock> getProductStocks() {
        return productStocks;
    }

    public void setProductStocks(List<ProductStock> productStocks) {
        this.productStocks = productStocks;
    }


    public static class ProductStock extends Product implements IWrapper<Product> {
        public ProductStock() {
        }
        public ProductStock(Product product) {
            this.copySource(product);
        }

        private double stock;

        public double getStock() {
            return stock;
        }

        public void setStock(double stock) {
            this.stock = stock;
        }
    }
}
