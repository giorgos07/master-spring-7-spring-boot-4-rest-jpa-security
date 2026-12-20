package eu.quento.jobportal.service.impl;

import eu.quento.jobportal.data.entity.Contact;
import eu.quento.jobportal.model.request.CreateContactRequestDto;
import eu.quento.jobportal.repository.ContactRepository;
import eu.quento.jobportal.service.abstraction.IContactService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ContactService implements IContactService {

    private final ContactRepository contactRepository;

    @Override
    public Long createContact(CreateContactRequestDto request) {
        Contact contact = contactRepository.save(toContact(request));
        return contact.getId();
    }

    private Contact toContact(CreateContactRequestDto request) {
        var contact = new Contact();
        BeanUtils.copyProperties(request, contact);
        contact.setStatus("New");

        return contact;
    }

}
