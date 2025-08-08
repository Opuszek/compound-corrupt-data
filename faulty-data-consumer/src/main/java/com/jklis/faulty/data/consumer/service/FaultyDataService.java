package com.jklis.faulty.data.consumer.service;

import com.jklis.data.service.commons.containers.OneByteBoolContainer;
import com.jklis.data.service.commons.containers.TwoByteValueContainer;
import static com.jklis.data.service.commons.containers.TwoByteValueContainer.Value.FALSE;
import static com.jklis.data.service.commons.containers.TwoByteValueContainer.Value.TRUE;
import static com.jklis.data.service.commons.containers.TwoByteValueContainer.Value.UNKNOWN;
import jakarta.annotation.PostConstruct;
import java.util.Collection;
import java.util.stream.IntStream;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class FaultyDataService {

    @Value("${data.tolerance}")
    private int tolerance;

    @PostConstruct
    public void checkValidity() {
        if (tolerance < 0 || tolerance > 100) {
            throw new IllegalStateException(
                    "Parameter data.tolerance must be an integer value between 0 and 100 inclusively");
        }
    }

    public TwoByteValueContainer compundData(Collection<OneByteBoolContainer> data) {
        TwoByteValueContainer.Value[] values
                = IntStream.range(0, OneByteBoolContainer.SIZE)
                        .mapToObj(i -> compoundValue(data, i))
                        .toArray(TwoByteValueContainer.Value[]::new);
        return new TwoByteValueContainer(values);

    }

    private TwoByteValueContainer.Value compoundValue(Collection<OneByteBoolContainer> data, int i) {
        long countOfTrues = data.stream().map(c -> c.get(i)).filter(v -> v).count();
        long countOfFalses = data.stream().map(c -> c.get(i)).filter(v -> !v).count();
        boolean isPositive = countOfTrues > countOfFalses;
        long smallerCount = isPositive ? countOfFalses : countOfTrues;
        double smallerShare = smallerCount * (100 / data.size());
        return smallerShare > (tolerance/2) ? UNKNOWN : isPositive ? TRUE : FALSE;
    }

}
