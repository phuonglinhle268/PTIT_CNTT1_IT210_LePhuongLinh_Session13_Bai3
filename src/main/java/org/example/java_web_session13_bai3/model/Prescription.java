package org.example.java_web_session13_bai3.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "prescriptions")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(
            mappedBy = "prescription",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY,
            orphanRemoval = true
    )
    private List<PrescriptionDetail> details;

}

//Vì sao thiếu CascadeType.ALL gây lỗi TransientObjectException?
//Bản chất:
//đang save(prescription)
//Nhưng bên trong: List<PrescriptionDetail> details;
// -> các object chưa được lưu (transient)

 // Khi KHÔNG có cascade:
//Hibernate chỉ lưu Prescription
//Nhưng thấy details là object chưa có trong DB
// -> Không biết xử lý -> ném lỗi

//Khi có CascadeType.ALL:
//@OneToMany(mappedBy = "prescription", cascade = CascadeType.ALL)
// Hibernate sẽ tự động:
//persist các PrescriptionDetail
//delete khi xóa cha
//update khi sửa

//Vì sao nên dùng FetchType.LAZY?
// Chỉ load details khi: prescription.getDetails()
//tối ưu hiệu năng và tránh load dữ liệu thừa
