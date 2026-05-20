package com.example.schoolmanagementsoftware.Service;

import com.example.schoolmanagementsoftware.Api.ApiException;
import lombok.RequiredArgsConstructor;
import com.example.schoolmanagementsoftware.Model.AddressModel;
import com.example.schoolmanagementsoftware.Model.TeacherModel;
import com.example.schoolmanagementsoftware.Repository.AddressRepository;
import com.example.schoolmanagementsoftware.Repository.TeacherRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AddressService {

    private final AddressRepository addressRepository;
    private final TeacherRepository teacherRepository;

    public void addTeacherAddress(Integer teacherId, AddressModel address) {
        TeacherModel teacher = teacherRepository.findTeacherModelById(teacherId);

        if (teacher == null) {
            throw new ApiException("Teacher not found");
        }

        addressRepository.save(address);

        teacher.setAddress(address);
        teacherRepository.save(teacher);
    }

    public void updateTeacherAddress(Integer teacherId, AddressModel updatedAddress) {
        TeacherModel teacher = teacherRepository.findTeacherModelById(teacherId);


        if (teacher == null || teacher.getAddress() == null) {
            throw new ApiException("Address not found for this teacher");
        }

        AddressModel address = teacher.getAddress();
        address.setArea(updatedAddress.getArea());
        address.setStreet(updatedAddress.getStreet());
        address.setBuildingNumber(updatedAddress.getBuildingNumber());

        addressRepository.save(address);
    }

    public void deleteTeacherAddress(Integer teacherId) {
        TeacherModel teacher = teacherRepository.findTeacherModelById(teacherId);

        if (teacher == null || teacher.getAddress() == null) {
            throw new ApiException("Address not found for this teacher");
        }

        AddressModel address = teacher.getAddress();

        teacher.setAddress(null);
        teacherRepository.save(teacher);

        addressRepository.delete(address);
    }
}