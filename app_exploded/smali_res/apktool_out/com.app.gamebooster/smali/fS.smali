.class public final LfS;
.super Ljava/lang/Object;

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final b:LgS;

.field public final c:LhS;


# direct methods
.method public synthetic constructor <init>(LgS;LhS;I)V
    .locals 0

    iput p3, p0, LfS;->a:I

    iput-object p1, p0, LfS;->b:LgS;

    iput-object p2, p0, LfS;->c:LhS;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    iget v0, p0, LfS;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LfS;->b:LgS;

    iget-object v0, v0, LgS;->b:Ljava/util/LinkedHashMap;

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    move-result-object v0

    iget-object v1, p0, LfS;->c:LhS;

    invoke-virtual {v1}, LhS;->p()Ljava/util/Set;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    invoke-static {v0, v1}, LlS1;->t0(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/LinkedHashSet;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LfS;->b:LgS;

    iget-object v0, v0, LgS;->a:Ljava/util/LinkedHashMap;

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    move-result-object v0

    iget-object v1, p0, LfS;->c:LhS;

    invoke-virtual {v1}, LhS;->o()Ljava/util/Set;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    invoke-static {v0, v1}, LlS1;->t0(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/LinkedHashSet;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
