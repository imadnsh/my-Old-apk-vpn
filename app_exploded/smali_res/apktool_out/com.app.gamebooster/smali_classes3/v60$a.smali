.class public final Lv60$a;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv60;-><init>(LWl0;LpD;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic i:Lv60;


# direct methods
.method public constructor <init>(Lv60;)V
    .locals 0

    iput-object p1, p0, Lv60$a;->i:Lv60;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    new-instance v0, Lx9;

    iget-object v1, p0, Lv60$a;->i:Lv60;

    iget-object v1, v1, Lv60;->a:LWl0;

    check-cast v1, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v1, v1, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-direct {v0, v1}, Lx9;-><init>(Landroid/content/Context;)V

    return-object v0
.end method
