.class final Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$2$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/PropProvidersKt;->rememberAnimatedValueWithRunner(Ljava/util/List;Ljava/lang/Object;Lmf2;LXB;I)Ld02;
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
.field final synthetic $anim:LMb;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LMb;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LMb;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LMb;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$2$1;->$anim:LMb;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$2$1;->$anim:LMb;

    invoke-virtual {v0}, LMb;->d()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
