.class public final synthetic Lgg;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lhg;


# direct methods
.method public synthetic constructor <init>(Lhg;I)V
    .locals 0

    iput p2, p0, Lgg;->a:I

    iput-object p1, p0, Lgg;->b:Lhg;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    iget v0, p0, Lgg;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lgg;->b:Lhg;

    iget-object v0, v0, Lhg;->b:LqK1;

    iget-object v0, v0, LqK1;->c:LD11;

    iget-object v0, v0, LD11;->b:Ljava/util/LinkedHashMap;

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v3, v1

    check-cast v3, Lw11;

    iget-object v3, v3, Lw11;->a:Ln11;

    instance-of v3, v3, LIz0;

    if-eqz v3, :cond_0

    goto :goto_0

    :cond_1
    move-object v1, v2

    :goto_0
    check-cast v1, Lw11;

    if-eqz v1, :cond_2

    iget-object v0, v1, Lw11;->a:Ln11;

    goto :goto_1

    :cond_2
    move-object v0, v2

    :goto_1
    instance-of v1, v0, LIz0;

    if-nez v1, :cond_3

    move-object v0, v2

    :cond_3
    check-cast v0, LIz0;

    if-eqz v0, :cond_4

    iget-object v2, v0, LIz0;->c:LT41;

    :cond_4
    return-object v2

    :pswitch_0
    iget-object v0, p0, Lgg;->b:Lhg;

    iget-object v0, v0, Lhg;->b:LqK1;

    iget-object v0, v0, LqK1;->c:LD11;

    iget-object v0, v0, LD11;->b:Ljava/util/LinkedHashMap;

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v3, v1

    check-cast v3, Lw11;

    iget-object v3, v3, Lw11;->a:Ln11;

    instance-of v3, v3, LIz0;

    if-eqz v3, :cond_5

    goto :goto_2

    :cond_6
    move-object v1, v2

    :goto_2
    check-cast v1, Lw11;

    if-eqz v1, :cond_7

    iget-object v0, v1, Lw11;->a:Ln11;

    goto :goto_3

    :cond_7
    move-object v0, v2

    :goto_3
    instance-of v1, v0, LIz0;

    if-nez v1, :cond_8

    goto :goto_4

    :cond_8
    move-object v2, v0

    :goto_4
    check-cast v2, LIz0;

    return-object v2

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
