// =============================================================================
//
//   Eager.java
//
//   (c) 2026, Christian Bachmaier <bachmaier@fim.uni-passau.de>
//
// =============================================================================

package annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Needed, as {@code {@literal @}Named} currently has no eager attribute similar
 * to the ancient {@code {@literal @}ManagedBean(eager = true)}. Only valid for
 * application scoped beans.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE})
public @interface Eager {
}

// -----------------------------------------------------------------------------
// end of file
// -----------------------------------------------------------------------------
