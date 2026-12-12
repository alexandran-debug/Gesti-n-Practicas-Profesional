
package cl.gpp.practicas;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class SeguridadControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void loginDebeSerPublico() throws Exception {
        mockMvc.perform(get("/login"))
                .andExpect(status().isOk());
    }

    @Test
    void usuarioSinAutenticarNoPuedeListarEstudiantes()
            throws Exception {
        mockMvc.perform(get("/api/practicas/estudiantes"))
                .andExpect(status().is3xxRedirection());
    }

    @Test
    @WithMockUser(username = "estudiante@gpp.cl", roles = "ESTUDIANTE")
    void estudianteNoPuedeListarTodosLosEstudiantes()
            throws Exception {
        mockMvc.perform(get("/api/practicas/estudiantes"))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(username = "profesor@gpp.cl", roles = "PROFESOR")
    void profesorNoPuedeConsultarPerfilPropioDeEstudiante()
            throws Exception {
        mockMvc.perform(get("/api/practicas/estudiantes/me"))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(username = "estudiante@gpp.cl", roles = "ESTUDIANTE")
    void estudianteNoPuedeListarTodasLasPracticas()
            throws Exception {
        mockMvc.perform(get("/api/practicas"))
                .andExpect(status().isForbidden());
    }
    @Test
@WithMockUser(username = "profesor@gpp.cl", roles = "PROFESOR")
void practicaInexistenteDebeResponder404() throws Exception {
    mockMvc.perform(get("/api/practicas/999999999"))
            .andExpect(status().isNotFound());
}
}
