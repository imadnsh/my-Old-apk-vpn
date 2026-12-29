.class public final synthetic LJ32;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:LYE1;

.field public final synthetic b:F

.field public final synthetic c:LSc;

.field public final synthetic d:Ljd;

.field public final synthetic e:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(LYE1;FLSc;Ljd;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJ32;->a:LYE1;

    iput p2, p0, LJ32;->b:F

    iput-object p3, p0, LJ32;->c:LSc;

    iput-object p4, p0, LJ32;->d:Ljd;

    iput-object p5, p0, LJ32;->e:Lkotlin/jvm/functions/Function1;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    check-cast p1, Ljava/lang/Long;

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    iget-object p1, p0, LJ32;->a:LYE1;

    iget-object p1, p1, LYE1;->a:Ljava/lang/Object;

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    move-object v0, p1

    check-cast v0, Lhd;

    iget v3, p0, LJ32;->b:F

    iget-object v4, p0, LJ32;->c:LSc;

    iget-object v5, p0, LJ32;->d:Ljd;

    iget-object v6, p0, LJ32;->e:Lkotlin/jvm/functions/Function1;

    invoke-static/range {v0 .. v6}, LeM;->A(Lhd;JFLSc;Ljd;Lkotlin/jvm/functions/Function1;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
