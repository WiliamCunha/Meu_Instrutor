import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.myapplication.data.repository.AuditoriaClienteRepository
import com.example.myapplication.data.repository.ClienteRepository
import com.example.myapplication.data.repository.CpfEmailValidatorRepository
import com.example.myapplication.data.repository.ProcessoCNHRepository
import com.example.myapplication.ui.viewmodel.ClienteViewModel
import kotlin.jvm.java

class ClienteViewModelFactory(
    private val clienteRepository: ClienteRepository,
    private val auditoriaRepository: AuditoriaClienteRepository,
    private val processoCNHRepository: ProcessoCNHRepository,
    private val cpfEmailValidator: CpfEmailValidatorRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ClienteViewModel::class.java)) {
            return ClienteViewModel(
                clienteRepository = clienteRepository,
                auditoriaRepository = auditoriaRepository,
                processoCNHRepository = processoCNHRepository,
                cpfEmailValidator = cpfEmailValidator
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
