.class final Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1$needsConstraintCheck$1$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1;->invoke(LXB;I)V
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
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final INSTANCE:Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1$needsConstraintCheck$1$1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1$needsConstraintCheck$1$1;

    invoke-direct {v0}, Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1$needsConstraintCheck$1$1;-><init>()V

    sput-object v0, Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1$needsConstraintCheck$1$1;->INSTANCE:Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1$needsConstraintCheck$1$1;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x1

    invoke-direct {p0, v0}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Lcom/adapty/ui/internal/ui/element/UIElement;)Ljava/lang/Boolean;
    .locals 1

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {p1}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->fillsColumnMainAxis(Lcom/adapty/ui/internal/ui/element/UIElement;)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, Lcom/adapty/ui/internal/ui/element/UIElement;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/ui/element/VStackElement$toComposable$1$needsConstraintCheck$1$1;->invoke(Lcom/adapty/ui/internal/ui/element/UIElement;)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method
