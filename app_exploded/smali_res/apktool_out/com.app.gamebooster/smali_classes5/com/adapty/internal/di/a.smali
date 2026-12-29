.class public final synthetic Lcom/adapty/internal/di/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/internal/data/serialization/extractors/ResponseDataExtractor;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, Lcom/adapty/internal/di/a;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final extract(LPB0;)LPB0;
    .locals 1

    iget v0, p0, Lcom/adapty/internal/di/a;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-static {p1}, Lcom/adapty/internal/di/Dependencies$init$2;->c(LPB0;)LPB0;

    move-result-object p1

    return-object p1

    :pswitch_0
    invoke-static {p1}, Lcom/adapty/internal/di/Dependencies$init$2;->b(LPB0;)LPB0;

    move-result-object p1

    return-object p1

    :pswitch_1
    invoke-static {p1}, Lcom/adapty/internal/di/Dependencies$init$2;->a(LPB0;)LPB0;

    move-result-object p1

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
