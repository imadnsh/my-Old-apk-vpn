.class public final Lxa2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:Leo1;

.field public final synthetic j:Lza2;

.field public final synthetic k:F


# direct methods
.method public constructor <init>(Leo1;Lza2;F)V
    .locals 0

    iput-object p1, p0, Lxa2;->i:Leo1;

    iput-object p2, p0, Lxa2;->j:Lza2;

    iput p3, p0, Lxa2;->k:F

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, Ldo1;

    iget-object v0, p0, Lxa2;->j:Lza2;

    iget-object v0, v0, Lza2;->d:LMb;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LMb;->d()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    :goto_0
    float-to-int v0, v0

    goto :goto_1

    :cond_0
    iget v0, p0, Lxa2;->k:F

    goto :goto_0

    :goto_1
    const/4 v1, 0x0

    iget-object v2, p0, Lxa2;->i:Leo1;

    invoke-static {p1, v2, v0, v1}, Ldo1;->q(Ldo1;Leo1;II)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
