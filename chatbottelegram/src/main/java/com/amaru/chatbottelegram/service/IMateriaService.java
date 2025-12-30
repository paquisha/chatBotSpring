package com.amaru.chatbottelegram.service;

import com.amaru.chatbottelegram.dto.MateriaDTO;

import java.util.List;

public interface IMateriaService {
    List<MateriaDTO> getMateriasPorCedula(String cedula);
}
