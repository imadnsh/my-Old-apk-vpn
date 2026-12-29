.class public final Lcom/vungle/ads/internal/ui/q;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lcom/vungle/ads/internal/ui/x;


# direct methods
.method public constructor <init>(Lcom/vungle/ads/internal/ui/x;)V
    .locals 0

    iput-object p1, p0, Lcom/vungle/ads/internal/ui/q;->a:Lcom/vungle/ads/internal/ui/x;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    check-cast p2, Ljava/lang/String;

    const-string v0, "errorMessage"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/vungle/ads/internal/ui/q;->a:Lcom/vungle/ads/internal/ui/x;

    invoke-virtual {v0, p2, p1}, Lcom/vungle/ads/internal/ui/x;->a(Ljava/lang/String;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
