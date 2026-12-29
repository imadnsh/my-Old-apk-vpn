.class public final Ldg2;
.super Lej;
.source "SourceFile"


# static fields
.field public static final b:LhJ1;

.field public static final c:Ldg2;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LhJ1;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, LhJ1;-><init>(I)V

    sput-object v0, Ldg2;->b:LhJ1;

    new-instance v0, Ldg2;

    sget-object v1, Ls00;->a:Ls00;

    invoke-direct {v0, v1}, Ldg2;-><init>(Ljava/util/List;)V

    sput-object v0, Ldg2;->c:Ldg2;

    return-void
.end method

.method public constructor <init>(Ljava/util/List;)V
    .locals 7

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Ll00;->a:Ll00;

    iput-object v0, p0, Lej;->a:Lai;

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LXd;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-class v1, LXd;

    sget-object v2, LIF1;->a:LJF1;

    invoke-virtual {v2, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    invoke-interface {v1}, LXD0;->h()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    sget-object v2, Ldg2;->b:LhJ1;

    invoke-virtual {v2, v1}, LhJ1;->h(Ljava/lang/String;)I

    move-result v1

    iget-object v2, p0, Lej;->a:Lai;

    invoke-virtual {v2}, Lai;->a()I

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_2

    const/4 v4, 0x1

    if-eq v2, v4, :cond_0

    goto :goto_1

    :cond_0
    iget-object v2, p0, Lej;->a:Lai;

    :try_start_0
    const-string v5, "null cannot be cast to non-null type org.jetbrains.kotlin.util.OneElementArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>"

    invoke-static {v2, v5}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Lpe1;
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0

    iget v4, v2, Lpe1;->b:I

    if-ne v4, v1, :cond_1

    new-instance v2, Lpe1;

    invoke-direct {v2, v1, v0}, Lpe1;-><init>(ILXd;)V

    iput-object v2, p0, Lej;->a:Lai;

    goto :goto_0

    :cond_1
    new-instance v5, Ldi;

    const/16 v6, 0x14

    new-array v6, v6, [Ljava/lang/Object;

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    iput-object v6, v5, Ldi;->a:[Ljava/lang/Object;

    iput v3, v5, Ldi;->b:I

    iget-object v2, v2, Lpe1;->a:LXd;

    invoke-virtual {v5, v4, v2}, Ldi;->b(ILXd;)V

    iput-object v5, p0, Lej;->a:Lai;

    :goto_1
    iget-object v2, p0, Lej;->a:Lai;

    invoke-virtual {v2, v1, v0}, Lai;->b(ILXd;)V

    goto :goto_0

    :catch_0
    move-exception p1

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "OneElementArrayMap"

    invoke-static {v2, v4, v1}, Lej;->a(Lai;ILjava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :cond_2
    iget-object v2, p0, Lej;->a:Lai;

    instance-of v4, v2, Ll00;

    if-eqz v4, :cond_3

    new-instance v2, Lpe1;

    invoke-direct {v2, v1, v0}, Lpe1;-><init>(ILXd;)V

    iput-object v2, p0, Lej;->a:Lai;

    goto :goto_0

    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "EmptyArrayMap"

    invoke-static {v2, v3, v0}, Lej;->a(Lai;ILjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    return-void
.end method
