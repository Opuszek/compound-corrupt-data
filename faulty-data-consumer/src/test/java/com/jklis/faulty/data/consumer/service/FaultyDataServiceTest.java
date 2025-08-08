package com.jklis.faulty.data.consumer.service;

import com.jklis.data.service.commons.containers.OneByteBoolContainer;
import com.jklis.data.service.commons.containers.TwoByteValueContainer;
import static com.jklis.data.service.commons.containers.TwoByteValueContainer.Value.FALSE;
import static com.jklis.data.service.commons.containers.TwoByteValueContainer.Value.TRUE;
import static com.jklis.data.service.commons.containers.TwoByteValueContainer.Value.UNKNOWN;
import java.util.Arrays;
import java.util.List;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = FaultyDataService.class)
@TestPropertySource(locations = "/application.properties")      //tolerance 40
public class FaultyDataServiceTest {

    @Autowired
    private FaultyDataService service;
    
    private final List<OneByteBoolContainer> testData = Arrays.asList(
            new OneByteBoolContainer(new boolean[]{true, false, false, false, true, false, true, false}),
            new OneByteBoolContainer(new boolean[]{true, true, true, true, true, false, false, false}),
            new OneByteBoolContainer(new boolean[]{true, false, true, false, true, true, true, false}),
            new OneByteBoolContainer(new boolean[]{true, false, true, true, true, false, true, false}),
            new OneByteBoolContainer(new boolean[]{false, false, true, true, false, false, false, false}),
            new OneByteBoolContainer(new boolean[]{true, false, false, false, true, false, true, true}),
            new OneByteBoolContainer(new boolean[]{true, false, true, true, true, false, true, false}),
            new OneByteBoolContainer(new boolean[]{true, false, false, true, true, false, false, false}),
            new OneByteBoolContainer(new boolean[]{true, true, true, false, true, true, true, false}),
            new OneByteBoolContainer(new boolean[]{true, false, true, false, true, false, true, false})
    );

    private final TwoByteValueContainer expectedResult = new TwoByteValueContainer(
            TRUE,
            FALSE,
            UNKNOWN,
            UNKNOWN,
            TRUE,
            FALSE,
            UNKNOWN,
            FALSE       
    );
    
    @Test
    public void FaultyDataServiceCompoundsDataCorrectly() {
        assertThat(service.compundData(testData), equalTo(expectedResult));
    }
    
            
            
            
            
            
            
            

}
