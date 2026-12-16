package br.com.pixmanager.infrastructure.rest.support;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ssl.SslBundles;
import org.springframework.stereotype.Component;

import javax.net.ssl.SSLContext;

/**
 * Identidade mTLS das chamadas aos gateways internos (docs/03-architecture.md §1.7). Vale SÓ para eles: webhook e QR falam com
 * terceiros e nunca recebem este certificado. {@code context == null} = sem mTLS (profile desligado).
 */
@Component
public class GatewayTls {

    public static final GatewayTls NONE = new GatewayTls((SSLContext) null);

    private final SSLContext context;

    @org.springframework.beans.factory.annotation.Autowired
    GatewayTls(SslBundles bundles, @Value("${pix.mtls.bundle:}") String bundle) {
        this(bundle.isBlank() ? null : bundles.getBundle(bundle).createSslContext());
    }

    private GatewayTls(SSLContext context) {
        this.context = context;
    }

    SSLContext context() {
        return context;
    }
}
