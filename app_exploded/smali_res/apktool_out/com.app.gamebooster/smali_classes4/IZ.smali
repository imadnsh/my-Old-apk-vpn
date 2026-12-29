.class public abstract LIZ;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LzZ;


# instance fields
.field public a:I

.field public final b:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(II)V
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const p1, 0x7fffffff

    :cond_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LIZ;->a:I

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LIZ;->b:Ljava/util/ArrayList;

    return-void
.end method


# virtual methods
.method public final c()Ljava/lang/String;
    .locals 6

    const/4 v4, 0x0

    const/16 v5, 0x3e

    iget-object v0, p0, LIZ;->b:Ljava/util/ArrayList;

    const-string v1, ",\n"

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-static/range {v0 .. v5}, Ltz;->X0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    move-result-object v0

    const-string v1, "<this>"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Loi;

    const/4 v2, 0x6

    invoke-direct {v1, v0, v2}, Loi;-><init>(Ljava/lang/Object;I)V

    new-instance v0, LNL1;

    const/16 v2, 0x18

    invoke-direct {v0, v2}, LNL1;-><init>(I)V

    invoke-static {v1, v0}, LuQ1;->o0(LpQ1;Lkotlin/jvm/functions/Function1;)LPd2;

    move-result-object v0

    const/4 v1, 0x0

    const/16 v2, 0x3e

    const-string v3, "\n"

    invoke-static {v0, v3, v1, v2}, LuQ1;->n0(LpQ1;Ljava/lang/String;LEb;I)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
