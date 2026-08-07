package com.smartclassroom.scheduler.modules.timetable.ga.random;

import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import org.springframework.stereotype.Component;

import java.security.SecureRandom;
import java.util.Random;

/**
 * Section 10: Randomization Provider.
 * Provides thread-safe, seedable, or secure random numbers for GA operators.
 */
@Component
public class RandomProvider {

    private final ThreadLocal<Random> randomThreadLocal = ThreadLocal.withInitial(Random::new);

    public Random getRandom(EvolutionConfig config) {
        if (config != null && config.isUseSecureRandom()) {
            return new SecureRandom();
        }
        if (config != null && config.isUseDeterministicMode() && config.getRandomSeed() != null) {
            return new Random(config.getRandomSeed());
        }
        return randomThreadLocal.get();
    }

    public double nextDouble(EvolutionConfig config) {
        return getRandom(config).nextDouble();
    }

    public int nextInt(int bound, EvolutionConfig config) {
        if (bound <= 0) return 0;
        return getRandom(config).nextInt(bound);
    }
}
