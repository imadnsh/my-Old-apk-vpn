.class public final synthetic LXF;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LyA1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/util/HashMap;


# direct methods
.method public synthetic constructor <init>(ILjava/util/HashMap;)V
    .locals 0

    iput p1, p0, LXF;->a:I

    iput-object p2, p0, LXF;->b:Ljava/util/HashMap;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/Map;
    .locals 1

    iget v0, p0, LXF;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LXF;->b:Ljava/util/HashMap;

    check-cast v0, Ljava/util/LinkedHashMap;

    return-object v0

    :pswitch_0
    iget-object v0, p0, LXF;->b:Ljava/util/HashMap;

    invoke-static {v0}, Lcom/swmansion/reanimated/ReanimatedPackage;->b(Ljava/util/HashMap;)Ljava/util/Map;

    move-result-object v0

    return-object v0

    :pswitch_1
    iget-object v0, p0, LXF;->b:Ljava/util/HashMap;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
