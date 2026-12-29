.class public final Llk;
.super LK8;
.source "SourceFile"


# instance fields
.field public final synthetic w:LaL1;


# direct methods
.method public constructor <init>(LHS;LaL1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Llk;->w:LaL1;

    return-void
.end method


# virtual methods
.method public final V(ILjava/lang/CharSequence;)V
    .locals 2

    const-string v0, "errString"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    packed-switch p1, :pswitch_data_0

    :pswitch_0
    const-string v0, "Unknown error (code: "

    const-string v1, ")"

    invoke-static {p1, v0, v1}, LGD0;->h(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :pswitch_1
    const-string p1, "No device credential"

    goto :goto_0

    :pswitch_2
    const-string p1, "Hardware not present"

    goto :goto_0

    :pswitch_3
    const-string p1, "No biometrics enrolled"

    goto :goto_0

    :pswitch_4
    const-string p1, "User canceled the authentication"

    goto :goto_0

    :pswitch_5
    const-string p1, "Lockout permanent"

    goto :goto_0

    :pswitch_6
    const-string p1, "Vendor error"

    goto :goto_0

    :pswitch_7
    const-string p1, "Lockout"

    goto :goto_0

    :pswitch_8
    const-string p1, "No space"

    goto :goto_0

    :pswitch_9
    const-string p1, "Timeout"

    goto :goto_0

    :pswitch_a
    const-string p1, "Unable to process"

    goto :goto_0

    :pswitch_b
    const-string p1, "Hardware unavailable"

    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ". "

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Lexpo/modules/securestore/AuthenticationException;

    invoke-direct {p2, p1}, Lexpo/modules/securestore/AuthenticationException;-><init>(Ljava/lang/String;)V

    invoke-static {p2}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    iget-object p2, p0, Llk;->w:LaL1;

    invoke-virtual {p2, p1}, LaL1;->resumeWith(Ljava/lang/Object;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_0
        :pswitch_0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_4
        :pswitch_1
    .end packed-switch
.end method

.method public final X(Ljo;)V
    .locals 1

    const-string v0, "result"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Llk;->w:LaL1;

    invoke-virtual {v0, p1}, LaL1;->resumeWith(Ljava/lang/Object;)V

    return-void
.end method
