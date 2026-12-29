.class public final synthetic LCN1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LDN1;


# direct methods
.method public synthetic constructor <init>(LDN1;I)V
    .locals 0

    iput p2, p0, LCN1;->a:I

    iput-object p1, p0, LCN1;->b:LDN1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    iget v0, p0, LCN1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LCN1;->b:LDN1;

    iget-object v0, v0, LDN1;->a:LHN1;

    iget-object v0, v0, LHN1;->e:LLl1;

    invoke-virtual {v0}, LLl1;->h()I

    move-result v0

    :goto_0
    int-to-float v0, v0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LCN1;->b:LDN1;

    iget-object v0, v0, LDN1;->a:LHN1;

    iget-object v0, v0, LHN1;->a:LLl1;

    invoke-virtual {v0}, LLl1;->h()I

    move-result v0

    goto :goto_0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
