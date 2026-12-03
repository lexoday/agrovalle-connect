package co.edu.agrovalleconnect.config;

import co.edu.agrovalleconnect.model.Categoria;
import co.edu.agrovalleconnect.model.Municipio;
import co.edu.agrovalleconnect.model.Producto;
import co.edu.agrovalleconnect.model.Productor;
import co.edu.agrovalleconnect.repository.CategoriaRepository;
import co.edu.agrovalleconnect.repository.MunicipioRepository;
import co.edu.agrovalleconnect.repository.ProductoRepository;
import co.edu.agrovalleconnect.repository.ProductorRepository;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/** Adds clearly labeled example offers only when the local profile is active. */
@Component
@Profile("local")
public class LocalDemoCatalogInitializer implements ApplicationRunner {

  private static final String DEMO_EMAIL = "catalogo-demo@agrovalle.local";
  private static final String DEMO_ID = "9999999999";
  private static final List<DemoOffer> OFFERS =
      List.of(
          new DemoOffer("Mango Demo Local", "Frutas", "Dagua", "3000", "25"),
          new DemoOffer("Aguacate (Demo)", "Frutas", "Cali", "4800", "35"),
          new DemoOffer("Banano (Demo)", "Frutas", "Palmira", "2200", "50"),
          new DemoOffer("Maracuya (Demo)", "Frutas", "Buga", "4200", "20"),
          new DemoOffer("Tomate chonto (Demo)", "Verduras", "Jamundí", "3200", "40"),
          new DemoOffer("Zanahoria (Demo)", "Verduras", "Tuluá", "2800", "32"),
          new DemoOffer("Frijol cargamanto (Demo)", "Granos", "Sevilla", "8500", "18"),
          new DemoOffer("Yuca (Demo)", "Tubérculos", "Candelaria", "1900", "45"));

  private final ProductoRepository productos;
  private final ProductorRepository productores;
  private final MunicipioRepository municipios;
  private final CategoriaRepository categorias;
  private final PasswordEncoder passwordEncoder;

  public LocalDemoCatalogInitializer(
      final ProductoRepository productos,
      final ProductorRepository productores,
      final MunicipioRepository municipios,
      final CategoriaRepository categorias,
      final PasswordEncoder passwordEncoder) {
    this.productos = productos;
    this.productores = productores;
    this.municipios = municipios;
    this.categorias = categorias;
    this.passwordEncoder = passwordEncoder;
  }

  @Override
  @Transactional
  public void run(final ApplicationArguments args) {
    if (OFFERS.stream().allMatch(offer -> productos.existsByNombreIgnoreCase(offer.name()))) {
      return;
    }

    Productor demoProducer = findOrCreateDemoProducer();
    for (DemoOffer offer : OFFERS) {
      if (!productos.existsByNombreIgnoreCase(offer.name())) {
        productos.save(createProduct(offer, demoProducer));
      }
    }
  }

  private Productor findOrCreateDemoProducer() {
    return productores
        .findByCorreoIgnoreCase(DEMO_EMAIL)
        .orElseGet(
            () -> {
              Productor producer = new Productor();
              producer.setNombres("AgroValle Demo");
              producer.setCedula(DEMO_ID);
              producer.setCorreo(DEMO_EMAIL);
              producer.setPasswordHash(passwordEncoder.encode(UUID.randomUUID().toString()));
              producer.setNombreFinca("Cultivos de muestra local");
              producer.setMunicipio(findMunicipality("Cali"));
              return productores.save(producer);
            });
  }

  private Producto createProduct(final DemoOffer offer, final Productor producer) {
    Categoria category =
        categorias
            .findByNombreIgnoreCase(offer.category())
            .orElseThrow(() -> new IllegalStateException("Missing demo category"));
    Municipio municipality = findMunicipality(offer.municipality());
    Producto product = new Producto();
    product.setProductor(producer);
    product.setNombre(offer.name());
    product.setCategoria(category);
    product.setMunicipio(municipality);
    product.setPrecio(new BigDecimal(offer.price()));
    product.setCantidadKg(new BigDecimal(offer.quantityKg()));
    return product;
  }

  private Municipio findMunicipality(final String name) {
    return municipios
        .findByNombreIgnoreCase(name)
        .orElseThrow(() -> new IllegalStateException("Missing demo municipality: " + name));
  }

  private record DemoOffer(
      String name, String category, String municipality, String price, String quantityKg) {}
}
