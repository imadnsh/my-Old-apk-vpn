.class public final synthetic LH32;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:LYE1;

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:LSc;

.field public final synthetic d:Lpd;

.field public final synthetic e:Ljd;

.field public final synthetic f:F

.field public final synthetic g:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(LYE1;Ljava/lang/Object;LSc;Lpd;Ljd;FLkotlin/jvm/functions/Function1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LH32;->a:LYE1;

    iput-object p2, p0, LH32;->b:Ljava/lang/Object;

    iput-object p3, p0, LH32;->c:LSc;

    iput-object p4, p0, LH32;->d:Lpd;

    iput-object p5, p0, LH32;->e:Ljd;

    iput p6, p0, LH32;->f:F

    iput-object p7, p0, LH32;->g:Lkotlin/jvm/functions/Function1;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    check-cast p1, Ljava/lang/Long;

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    new-instance v0, Lhd;

    iget-object p1, p0, LH32;->c:LSc;

    move-wide v4, v1

    invoke-interface {p1}, LSc;->e()Lmf2;

    move-result-object v2

    invoke-interface {p1}, LSc;->g()Ljava/lang/Object;

    move-result-object v6

    new-instance v9, LI32;

    const/4 v1, 0x1

    iget-object v10, p0, LH32;->e:Ljd;

    invoke-direct {v9, v1, v10}, LI32;-><init>(ILjd;)V

    iget-object v1, p0, LH32;->b:Ljava/lang/Object;

    iget-object v3, p0, LH32;->d:Lpd;

    move-wide v7, v4

    invoke-direct/range {v0 .. v9}, Lhd;-><init>(Ljava/lang/Object;Lmf2;Lpd;JLjava/lang/Object;JLte0;)V

    iget v3, p0, LH32;->f:F

    iget-object v6, p0, LH32;->g:Lkotlin/jvm/functions/Function1;

    move-wide v1, v4

    move-object v5, v10

    move-object v4, p1

    invoke-static/range {v0 .. v6}, LeM;->A(Lhd;JFLSc;Ljd;Lkotlin/jvm/functions/Function1;)V

    iget-object p1, p0, LH32;->a:LYE1;

    iput-object v0, p1, LYE1;->a:Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
