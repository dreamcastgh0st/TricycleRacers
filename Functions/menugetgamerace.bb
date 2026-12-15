Function menugetgamerace.gamerace(arg0%)
    Local local0%
    Local local1.gamerace
    local0 = 0
    For local1 = Each gamerace
        If (arg0 = local0) Then
            Return local1
        EndIf
        local0 = (local0 + $01)
    Next
    Return Null
    Return Null
End Function
