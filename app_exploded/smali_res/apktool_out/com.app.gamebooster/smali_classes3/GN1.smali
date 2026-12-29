.class public final synthetic LGN1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LHN1;


# direct methods
.method public synthetic constructor <init>(LHN1;I)V
    .locals 0

    iput p2, p0, LGN1;->a:I

    iput-object p1, p0, LGN1;->b:LHN1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    iget v0, p0, LGN1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LGN1;->b:LHN1;

    iget-object v0, v0, LHN1;->a:LLl1;

    invoke-virtual {v0}, LLl1;->h()I

    move-result v0

    if-lez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LGN1;->b:LHN1;

    iget-object v1, v0, LHN1;->a:LLl1;

    invoke-virtual {v1}, LLl1;->h()I

    move-result v1

    iget-object v0, v0, LHN1;->e:LLl1;

    invoke-virtual {v0}, LLl1;->h()I

    move-result v0

    if-ge v1, v0, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
