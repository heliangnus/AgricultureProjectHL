package Earth.API;

import lombok.Data;

@Data
public class ErrorInfo {
    private String id_error;
    private String app_code;
    private String date_acc;
    private String num_jrn_no;
    private String typ_acc_err;
    private String ind_uncmpl;
    private String id_dc_err_dtal;
    private String id_cl_err_dtal;
    private String id_uncmpl_err;
    private String num_seq_req;
    private String cod_brch_ou;

    private String proc_id;
    private String task_id;

    private String task_key;//工作节点刘
    private String task_name;
    private String task_desc;

}
