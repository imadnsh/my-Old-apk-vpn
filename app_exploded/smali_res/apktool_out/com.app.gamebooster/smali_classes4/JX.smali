.class public final LJX;
.super LHw0;
.source "SourceFile"


# instance fields
.field public final synthetic e:LHw0;


# direct methods
.method public constructor <init>(LHw0;)V
    .locals 0

    iput-object p1, p0, LJX;->e:LHw0;

    const/16 p1, 0x15

    invoke-direct {p0, p1}, LHw0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final F(LKU0;)Ljava/lang/Object;
    .locals 1

    iget-object p1, p0, LJX;->e:LHw0;

    iget-object p1, p1, LHw0;->c:Ljava/lang/Object;

    check-cast p1, LwU1;

    check-cast p1, Ljava/lang/Float;

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    const v0, 0x40233333    # 2.55f

    mul-float/2addr p1, v0

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    return-object p1
.end method
