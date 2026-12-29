.class public final Lko2;
.super Llo2;
.source "SourceFile"


# instance fields
.field public final i:F


# direct methods
.method public constructor <init>(LwB1;Ljava/lang/reflect/Method;F)V
    .locals 1

    .line 1
    const-string v0, "number"

    invoke-direct {p0, p1, v0, p2}, Llo2;-><init>(LwB1;Ljava/lang/String;Ljava/lang/reflect/Method;)V

    .line 2
    iput p3, p0, Lko2;->i:F

    return-void
.end method

.method public constructor <init>(LxB1;Ljava/lang/reflect/Method;IF)V
    .locals 1

    .line 3
    const-string v0, "number"

    invoke-direct {p0, p1, v0, p2, p3}, Llo2;-><init>(LxB1;Ljava/lang/String;Ljava/lang/reflect/Method;I)V

    .line 4
    iput p4, p0, Lko2;->i:F

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    if-nez p2, :cond_0

    iget p1, p0, Lko2;->i:F

    goto :goto_0

    :cond_0
    check-cast p2, Ljava/lang/Double;

    invoke-virtual {p2}, Ljava/lang/Double;->floatValue()F

    move-result p1

    :goto_0
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    return-object p1
.end method
