Function tracksave%(arg0$)
    Local local0%
    Local local1%
    Local local2.bezier
    Local local3%
    Local local4%
    Local local5.obj
    Local local6.powerup
    Local local7.light
    local0 = writefile(arg0)
    writeline(local0, "RacerTrack")
    writeline(local0, (Str tracksky))
    writeline(local0, (Str trackground))
    writeline(local0, (Str trackweather))
    writeline(local0, (Str trackfogcolorr))
    writeline(local0, (Str trackfogcolorg))
    writeline(local0, (Str trackfogcolorb))
    writeline(local0, (Str trackfogintensity))
    writeline(local0, (Str trackbrush))
    writeline(local0, (Str trackbrushwall))
    writeline(local0, (Str trackwidth))
    writeline(local0, (Str trackheight))
    writeline(local0, (Str tracksec))
    writeline(local0, (Str tracklighttype))
    writeline(local0, (Str tracklightsec))
    local1 = $00
    For local2 = Each bezier
        local1 = (local1 + $01)
    Next
    writeline(local0, (Str local1))
    For local2 = Each bezier
        For local1 = $00 To $03 Step $01
            writeline(local0, (Str local2\px[local1]))
            writeline(local0, (Str local2\pz[local1]))
        Next
    Next
    For local2 = Each bezier
        writeline(local0, (Str bezierfindsave(local2\Field4)))
        writeline(local0, (Str bezierfindsave(local2\Field5)))
    Next
    For local3 = $00 To $FF Step $01
        For local4 = $00 To $FF Step $01
            writeline(local0, (Str worldheight(local3, local4)))
        Next
    Next
    local1 = $00
    For local5 = Each obj
        local1 = (local1 + $01)
    Next
    writeline(local0, (Str local1))
    For local5 = Each obj
        writeline(local0, (Str local5\Field0))
        writeline(local0, (Str local5\Field1))
        writeline(local0, (Str local5\Field2))
        writeline(local0, (Str local5\Field3))
        writeline(local0, (Str local5\Field4))
        writeline(local0, (Str local5\Field5))
        writeline(local0, (Str local5\Field6))
    Next
    local1 = $00
    For local6 = Each powerup
        local1 = (local1 + $01)
    Next
    writeline(local0, (Str local1))
    For local6 = Each powerup
        writeline(local0, (Str local6\Field4))
        writeline(local0, (Str local6\Field0))
        writeline(local0, (Str local6\Field1))
        writeline(local0, (Str local6\Field2))
    Next
    local1 = $00
    For local7 = Each light
        local1 = (local1 + $01)
    Next
    writeline(local0, (Str local1))
    For local7 = Each light
        writeline(local0, (Str local7\Field0))
        writeline(local0, (Str local7\Field1))
        writeline(local0, (Str local7\Field2))
        writeline(local0, (Str local7\Field3))
        writeline(local0, (Str local7\Field4))
        writeline(local0, (Str local7\Field5))
        writeline(local0, (Str local7\Field6))
        writeline(local0, (Str local7\Field7))
    Next
    closefile(local0)
    Return $00
End Function
