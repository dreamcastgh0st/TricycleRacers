Function menuupdatecustommaps%(arg0$)
    Local local0%
    Local local1$
    Local local2.menucustommap
    Local local3%
    Local local4$
    alphasetvalue("custommaps", "-1", "")
    local0 = readdir(arg0)
    local1 = ""
    Delete Each menucustommap
    local2 = (New menucustommap)
    local3 = 0
    Repeat
        local4 = nextfile(local0)
        If (local4 = "") Then
            Exit
        EndIf
        If (((local4 <> ".") And (local4 <> "..")) <> 0) Then
            local2\Field0 = ((local2\Field0 + local4) + "|")
            local3 = (local3 + $01)
            If (local3 >= $0A) Then
                local3 = $00
                local2 = (New menucustommap)
            EndIf
        EndIf
    Forever
    If (len(local2\Field0) <= $01) Then
        Delete (Last menucustommap)
    EndIf

    If (menucustommapsselected = Null) Then
        menucustommapsselected = (First menucustommap)
    EndIf
    menuupdatecustommapsgadget(menucustommapsselected)

    If ((((First menucustommap) = Null) Or ((First menucustommap) = (Last menucustommap))) <> 0) Then
        alphahide("customup")
        alphahide("customdown")
    Else
        alphashow("customup")
        alphashow("customdown")
    EndIf

    Return $00
End Function
