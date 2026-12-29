.class final Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt$ScaleVectorConverter$2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lkotlin/jvm/functions/Function1;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lod;",
        "it",
        "Lcom/adapty/ui/internal/ui/attributes/Scale;",
        "invoke",
        "(Lod;)Lcom/adapty/ui/internal/ui/attributes/Scale;",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# static fields
.field public static final INSTANCE:Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt$ScaleVectorConverter$2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt$ScaleVectorConverter$2;

    invoke-direct {v0}, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt$ScaleVectorConverter$2;-><init>()V

    sput-object v0, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt$ScaleVectorConverter$2;->INSTANCE:Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt$ScaleVectorConverter$2;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x1

    invoke-direct {p0, v0}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Lod;)Lcom/adapty/ui/internal/ui/attributes/Scale;
    .locals 4

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Lcom/adapty/ui/internal/ui/attributes/Scale;

    new-instance v1, Lcom/adapty/ui/internal/ui/attributes/Point;

    .line 3
    iget v2, p1, Lod;->a:F

    .line 4
    iget v3, p1, Lod;->b:F

    .line 5
    invoke-direct {v1, v2, v3}, Lcom/adapty/ui/internal/ui/attributes/Point;-><init>(FF)V

    new-instance v2, Lcom/adapty/ui/internal/ui/attributes/Point;

    .line 6
    iget v3, p1, Lod;->c:F

    .line 7
    iget p1, p1, Lod;->d:F

    .line 8
    invoke-direct {v2, v3, p1}, Lcom/adapty/ui/internal/ui/attributes/Point;-><init>(FF)V

    invoke-direct {v0, v1, v2}, Lcom/adapty/ui/internal/ui/attributes/Scale;-><init>(Lcom/adapty/ui/internal/ui/attributes/Point;Lcom/adapty/ui/internal/ui/attributes/Point;)V

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lod;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/ui/NavigatorAnimationsKt$ScaleVectorConverter$2;->invoke(Lod;)Lcom/adapty/ui/internal/ui/attributes/Scale;

    move-result-object p1

    return-object p1
.end method
