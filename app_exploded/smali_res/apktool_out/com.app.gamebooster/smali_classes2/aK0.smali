.class public final LaK0;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Landroid/content/Context;

.field public final synthetic k:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Ljava/lang/String;I)V
    .locals 0

    iput p3, p0, LaK0;->i:I

    iput-object p1, p0, LaK0;->j:Landroid/content/Context;

    iput-object p2, p0, LaK0;->k:Ljava/lang/String;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    iget v0, p0, LaK0;->i:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LaK0;->k:Ljava/lang/String;

    const/4 v1, 0x0

    iget-object v2, p0, LaK0;->j:Landroid/content/Context;

    invoke-virtual {v2, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "context.getSharedPrefere\u2026me, Context.MODE_PRIVATE)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0

    :pswitch_0
    iget-object v0, p0, LaK0;->j:Landroid/content/Context;

    iget-object v1, p0, LaK0;->k:Ljava/lang/String;

    invoke-static {v0, v1}, LUv2;->a0(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;

    move-result-object v0

    return-object v0

    :pswitch_1
    iget-object v0, p0, LaK0;->j:Landroid/content/Context;

    iget-object v1, p0, LaK0;->k:Ljava/lang/String;

    invoke-static {v0, v1}, LpY0;->m(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
