.class public final Lhb0;
.super LLQ;
.source "SourceFile"

# interfaces
.implements Lnd1;
.implements LNC;


# instance fields
.field public final c:Ljb0;

.field public d:LOL0;


# direct methods
.method public constructor <init>()V
    .locals 9

    invoke-direct {p0}, LLQ;-><init>()V

    new-instance v0, Ljb0;

    new-instance v1, LGg;

    const/4 v7, 0x0

    const/4 v8, 0x1

    const/4 v2, 0x2

    const-class v4, Lhb0;

    const-string v5, "onFocusStateChange"

    const-string v6, "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V"

    move-object v3, p0

    invoke-direct/range {v1 .. v8}, LGg;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    const/16 v2, 0x9

    const/4 v4, 0x0

    invoke-direct {v0, v4, v2, v1}, Ljb0;-><init>(IILkotlin/jvm/functions/Function2;)V

    invoke-virtual {p0, v0}, LLQ;->r0(LJQ;)V

    iput-object v0, v3, Lhb0;->c:Ljb0;

    return-void
.end method


# virtual methods
.method public final E()V
    .locals 3

    new-instance v0, LYE1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v1, Lf3;

    const/4 v2, 0x7

    invoke-direct {v1, v2, v0, p0}, Lf3;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-static {p0, v1}, Lpe0;->I(Lg11;Lte0;)V

    iget-object v0, v0, LYE1;->a:Ljava/lang/Object;

    check-cast v0, LOL0;

    iget-object v1, p0, Lhb0;->c:Ljb0;

    invoke-virtual {v1}, Ljb0;->w0()Leb0;

    move-result-object v1

    invoke-virtual {v1}, Leb0;->a()Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v1, p0, Lhb0;->d:LOL0;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, LOL0;->b()V

    :cond_0
    if-eqz v0, :cond_1

    invoke-virtual {v0}, LOL0;->a()LOL0;

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    iput-object v0, p0, Lhb0;->d:LOL0;

    :cond_2
    return-void
.end method
