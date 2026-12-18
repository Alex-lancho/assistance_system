package system.assistance.modules.attendance.infrastructure.in.web.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import system.assistance.modules.attendance.application.ports.in.reader.CreateReaderUseCase;
import system.assistance.modules.attendance.application.ports.in.reader.ListReaderUseCase;
import system.assistance.modules.attendance.infrastructure.in.web.dto.request.reader.CreateReaderRequest;
import system.assistance.modules.attendance.infrastructure.in.web.dto.response.ReaderResponse;
import system.assistance.shared.web.response.ApiResponse;

import java.util.List;

@RestController
@RequestMapping("/reader")
public class RaderController {

    private final CreateReaderUseCase createReaderUseCase;
    private final ListReaderUseCase listReaderUseCase;

    public RaderController(
        CreateReaderUseCase createReaderUseCase,
        ListReaderUseCase listReaderUseCase
    ) {
        this.createReaderUseCase = createReaderUseCase;
        this.listReaderUseCase = listReaderUseCase;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ReaderResponse>> createReader(
        @Valid @RequestBody CreateReaderRequest request
    ){
        ReaderResponse response = createReaderUseCase.execute(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(
            ApiResponse.ok(
                HttpStatus.CREATED.value(),
                "Lector registrado correctamente",
                response
            )
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ReaderResponse>>> listReader(){
        List<ReaderResponse> response = listReaderUseCase.execute();
        return ResponseEntity.ok(
            ApiResponse.ok(
                HttpStatus.OK.value(),
                "Lectores obtenidos corectamente",
                response
            )
        );
    }
}
