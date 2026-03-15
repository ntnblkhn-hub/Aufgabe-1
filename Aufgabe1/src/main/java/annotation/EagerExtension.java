// =============================================================================
//
//   EagerExtension.java
//
//   (c) 2026, Christian Bachmaier <bachmaier@fim.uni-passau.de>
//
// =============================================================================

package annotation;

import java.util.ArrayList;
import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.enterprise.inject.spi.AfterDeploymentValidation;
import jakarta.enterprise.inject.spi.Bean;
import jakarta.enterprise.inject.spi.BeanManager;
import jakarta.enterprise.inject.spi.Extension;
import jakarta.enterprise.inject.spi.ProcessBean;

public class EagerExtension implements Extension {

    private List<Bean<?>> eagerBeansList = new ArrayList<Bean<?>>();

    public <T> void collect(@Observes ProcessBean<T> event) {
        if (event.getAnnotated().isAnnotationPresent(Eager.class)
                && event.getAnnotated().isAnnotationPresent(
                    ApplicationScoped.class)) {
            eagerBeansList.add(event.getBean());
        }
    }

    public void load(@Observes AfterDeploymentValidation event,
            BeanManager beanManager) {
        for (Bean<?> bean : eagerBeansList) {
            // Note that toString() is important to instantiate the bean.
            beanManager.getReference(bean, bean.getBeanClass(),
                beanManager.createCreationalContext(bean)).toString();
        }
    }

}

// -----------------------------------------------------------------------------
// end of file
// -----------------------------------------------------------------------------
