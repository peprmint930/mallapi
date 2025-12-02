package org.zerock.mallapi.service;

import org.zerock.mallapi.domain.dto.PageRequestDTO;
import org.zerock.mallapi.domain.dto.PageResponseDTO;
import org.zerock.mallapi.domain.dto.TodoDTO;

public interface TodoService {
    Long register(TodoDTO todoDTO);

    TodoDTO get(Long tno);

    void modify(TodoDTO todoDTO);

    void remove(Long tno);

    PageResponseDTO<TodoDTO> list(PageRequestDTO pageRequestDTO);
}