Function trackloadbezier%(arg0$)
    Local local0.bezier
    Local local1%
    Local local2$
    Local local3%
    Local local4%
    Local local5%
    For local0 = Each bezier
        bezierdelete(local0)
    Next
    local1 = readfile(arg0)
    local2 = readline(local1)
    If (local2 <> "RacerTrack") Then
        closefile(local1)
        Return $00
    EndIf
    readline(local1)
    readline(local1)
    readline(local1)
    readline(local1)
    readline(local1)
    readline(local1)
    readline(local1)
    readline(local1)
    readline(local1)
    readline(local1)
    readline(local1)
    readline(local1)
    readline(local1)
    readline(local1)
    local3 = (Int readline(local1))
    For local4 = $01 To local3 Step $01
        local0 = (New bezier)
        For local5 = $00 To $03 Step $01
            local0\px[local5] = (Float readline(local1))
            local0\pz[local5] = (Float readline(local1))
        Next
    Next
    For local0 = Each bezier
        local0\Field4 = bezierfindload((Int readline(local1)))
        local0\Field5 = bezierfindload((Int readline(local1)))
        local0\len = bezierlength(local0)
    Next
    closefile(local1)
    Return $00
End Function
