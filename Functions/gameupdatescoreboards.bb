Function gameupdatescoreboards%()
    Local local0%
    Local local1.player
    Local local2$
    Local local3%
    Local local5.player
    Local local6%
    Local local7.player
    Local local8.player
    local0 = $00
    For local1 = Each player
        local0 = (local0 + $01)
    Next
    local2 = ""
    For local3 = $01 To local0 Step $01
        Select local3
            Case $01
                local2 = (local2 + "1st|")
            Case $02
                local2 = (local2 + "2nd|")
            Case $03
                local2 = (local2 + "3nd|")
            Default
                local2 = ((local2 + (Str local3)) + "th|")
        End Select
    Next
    alphasetvalue("raceoverpos", "0", left(local2, (len(local2) - $01)))
    alphasetvalue("scorepos", "0", left(local2, (len(local2) - $01)))
    local2 = ""
    For local1 = Each player
        local2 = ((local2 + local1\Field0) + "|")
    Next
    alphasetvalue("raceovername", "0", left(local2, (len(local2) - $01)))
    local2 = ""
    For local1 = Each player
        local2 = ((local2 + (Chr (local1\Field1 + 65))) + "|")
    Next
    alphasetvalue("raceoverheads", "0", left(local2, (len(local2) - $01)))
    local2 = ""
    For local1 = Each player
        local2 = ((local2 + (Str local1\Field43)) + "|")
    Next
    alphasetvalue("raceoverscore", "0", left(local2, (len(local2) - $01)))
    local5 = (First player)
    local6 = $01
    While (local6 <> 0)
        local6 = $00
        local7 = (Last player)
        While (local7 <> local5)
            local8 = (Before local7)
            If (local8 = Null) Then
                Exit
            EndIf
            If (local7\Field44 > local8\Field44) Then
                Insert local8 After local7
                local6 = $01
            Else
                local7 = local8
            EndIf
        Wend
        local5 = (After local7)
    Wend
    local2 = ""
    For local1 = Each player
        local2 = ((local2 + local1\Field0) + "|")
    Next
    alphasetvalue("scorename", "0", left(local2, (len(local2) - $01)))
    local2 = ""
    For local1 = Each player
        local2 = ((local2 + (Chr (local1\Field1 + 65))) + "|")
    Next
    alphasetvalue("scoreheads", "0", left(local2, (len(local2) - $01)))
    local2 = ""
    For local1 = Each player
        local2 = ((local2 + (Str local1\Field44)) + "|")
    Next
    alphasetvalue("scorescore", "0", left(local2, (len(local2) - $01)))
    Return $00
End Function
