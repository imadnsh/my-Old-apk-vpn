.class final Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt$animateBackgroundColor$startAlpha$1$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt;->animateBackgroundColor-RPmYEkk(Lcom/adapty/ui/internal/ui/attributes/Animation;JLXB;I)Ld02;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lte0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $staticColor:J


# direct methods
.method public constructor <init>(J)V
    .locals 0

    iput-wide p1, p0, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt$animateBackgroundColor$startAlpha$1$1;->$staticColor:J

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public synthetic invoke()Ljava/lang/Object;
    .locals 3

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt$animateBackgroundColor$startAlpha$1$1;->invoke-0d7_KjU()J

    move-result-wide v0

    new-instance v2, Lzz;

    invoke-direct {v2, v0, v1}, Lzz;-><init>(J)V

    return-object v2
.end method

.method public final invoke-0d7_KjU()J
    .locals 2

    iget-wide v0, p0, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt$animateBackgroundColor$startAlpha$1$1;->$staticColor:J

    return-wide v0
.end method
