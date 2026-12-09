package com.prmplatform.parqhub;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.prmplatform.parqhub.model.ParkingLot;
import com.prmplatform.parqhub.model.ParkingSlot;
import com.prmplatform.parqhub.repository.ParkingSlotRepository;
import com.prmplatform.parqhub.service.ParkingLotService;

@ExtendWith(MockitoExtension.class)
class ParkingLotServiceTest {

    @Mock
    private ParkingSlotRepository parkingSlotRepository;

    @InjectMocks
    private ParkingLotService parkingLotService;

    @Test
    void deveCriarVagasQuandoEstacionamentoTiverVagasPositivas() {
        ParkingLot lot = new ParkingLot();
        lot.setId(1L);
        lot.setTotalSlots(3);

        parkingLotService.createParkingSlotsForLot(lot);

        verify(parkingSlotRepository, times(3)).save(any(ParkingSlot.class));
    }

    @Test
    void naoDeveCriarVagasQuandoEstacionamentoTiverZeroVagas() {
        ParkingLot lot = new ParkingLot();
        lot.setId(2L);
        lot.setTotalSlots(0);

        parkingLotService.createParkingSlotsForLot(lot);

        verify(parkingSlotRepository, never()).save(any(ParkingSlot.class));
    }
}
