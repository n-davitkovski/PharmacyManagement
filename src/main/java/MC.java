import com.pharmacymanager.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Objects;

@RestController
class MainController {

    @Autowired
    public PharmacyRepository pharmacyRepository;
    @Autowired
    public ProductRepository productRepository;
    @Autowired
    public ManufacturersRepository manufacturersRepository;
    @Autowired
    public PharmacistsRepository pharmacistsRepository;
    @Autowired
    public PharmacyProductsRepository pharmacyProductsRepository;
    @Autowired
    public PharmacyManufacturerRepository pharmacyManufacturerRepository;
    @Autowired
    public DistributerRepository distributerRepository;
    @Autowired
    public DistributerManufacturerRepository distributerManufacturerRepository;
    @Autowired
    public PharmacyDistributerRepository pharmacyDistributerRepository;

    @PostMapping("/pharmacy-products")
    public void addProductsToPharmacy(@RequestBody PharmacyProduct p) {
        pharmacyProductsRepository.save(p);
    }

    @PostMapping("/pharmacies")
    public Pharmacy addPharmacy(@RequestBody Pharmacy p) {
        pharmacyRepository.save(p);
        return p;
    }

    @GetMapping("/all-pharmacies")
    public ArrayList<Pharmacy> getAllPharmacies() {

        return pharmacyRepository.findAll();
    }

    @GetMapping("/pharmacy-by-name/{name}")
    public Pharmacy getPharmacyByName(@PathVariable String name) {
        return pharmacyRepository.findByName(name);
    }

    @PostMapping("/products")
    public Product addProduct(@RequestBody Product p) {
        productRepository.save(p);
        return p;
    }

    @GetMapping("/products-by-price/{price}")
    public ArrayList<Product> getProductsByPrice(@PathVariable Integer price, @RequestParam String operation) {
        if (Objects.equals(operation, "greater_than")) {
            return productRepository.findByPriceGreaterThan(price);
        }
        return productRepository.findByPriceLessThan(price);
    }


    @PostMapping("/manufacturers")
    public Manufacturer addManufacturers(@RequestBody Manufacturer m) {
        manufacturersRepository.save(m);
        return m;
    }


    @PostMapping("/pharmacists")
    public Pharmacist addPharmacist(@RequestBody Pharmacist p) {
        pharmacistsRepository.save(p);
        return p;
    }

    @GetMapping("/products-by-manufacturer/{manufacturer_id}")
    public ArrayList<Product> getProductsByManufacturer_id(@PathVariable int manufacturer_id) {
        return productRepository.findProductsByManufacturerId(manufacturer_id);
    }

    @GetMapping("/pharmacists-by-pharmacy/{pharmacy_id}")
    public ArrayList<Pharmacist> getPharmacistsByPharmacyId(@PathVariable int pharmacy_id) {
        return pharmacistsRepository.findPharmacistsByPharmacyId(pharmacy_id);
    }

    @GetMapping("/products-by-pharmacy/{pharmacy_id}")
    public ArrayList<Product> getProductsInPharmacy(@PathVariable int pharmacy_id) {
        ArrayList<PharmacyProduct> productsForPharmacyIds = pharmacyProductsRepository.findByPharmacyId(pharmacy_id);
        ArrayList<Product> returnProducts = new ArrayList<>();
        for (int i = 0; i < productsForPharmacyIds.size(); i++) {
            returnProducts.add(productRepository.findById(productsForPharmacyIds.get(i).product_id).get());
        }
        return returnProducts;
    }

    @GetMapping("/manufacturers-by-pharmacy/{pharmacy_id}")
    public ArrayList<Manufacturer> getManufacturersByPharmacyId(@PathVariable int pharmacy_id) {
        ArrayList<PharmacyManufacturer> manufacturersByPharmacyId = pharmacyManufacturerRepository.findManufacturersByPharmacyId(pharmacy_id);
        ArrayList<Manufacturer> returnManufacturers = new ArrayList<>();
        for (int i = 0; i < manufacturersByPharmacyId.size(); i++) {
            returnManufacturers.add(manufacturersRepository.findById(manufacturersByPharmacyId.get(i).manufacturer_id).get());
        }
        return returnManufacturers;
    }

    @PostMapping("/distributers")
    public Distributer addDistributer(@RequestBody Distributer d) {
        distributerRepository.save(d);
        return d;
    }

    @GetMapping("/manufacturers-by-distributer/{distributer_id}")
    public ArrayList<Manufacturer> getManufacturersByDistributerId(@PathVariable int distributer_id) {
        ArrayList<DistributerManufacturer> manufacturersByDistributer = distributerManufacturerRepository.findByDistributerId(distributer_id);
        ArrayList<Manufacturer> returnManufacturers = new ArrayList<>();
        for (int i = 0; i < manufacturersByDistributer.size(); i++) {
            returnManufacturers.add(manufacturersRepository.findById(manufacturersByDistributer.get(i).manufacturer_id).get());
        }
        return returnManufacturers;
    }

    @GetMapping("/pharmacies-by-distributer/{distributer_id}")
    public ArrayList<Pharmacy> getPharmaciesByDistributerId(@PathVariable int distributer_id) {
        ArrayList<PharmacyDistributer> pharmacyDistributers = pharmacyDistributerRepository.findPharmacyDistributerByDistributerId(distributer_id);
        ArrayList<Pharmacy> returnPharmacies = new ArrayList<>();
        for (int i = 0; i < pharmacyDistributers.size(); i++) {
            returnPharmacies.add(pharmacyRepository.findById(pharmacyDistributers.get(i).pharmacy_id).get());
        }
        return returnPharmacies;
    }

    @GetMapping("/products-by-distributer/{distributer_id}")
    public ArrayList<Product> getProductsByDistributerId(@PathVariable int distributer_id) {
        return productRepository.findProductByDistributerId(distributer_id);
    }

    @PutMapping("/pharmacists/{id}/{salary}")
    public void addSalaryToPharmacist(@PathVariable int id, @PathVariable int salary) {
        pharmacistsRepository.changeSalaryOfPharmacist(salary,id);
    }
}