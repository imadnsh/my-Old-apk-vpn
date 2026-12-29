.class public final Lcom/adapty/ui/internal/utils/VisualValue;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lcom/adapty/internal/utils/InternalAdaptyApi;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/utils/VisualValue$Type;,
        Lcom/adapty/ui/internal/utils/VisualValue$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0007\u0018\u0000 \u000c2\u00020\u0001:\u0002\u000c\rB\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007R\u0017\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0008\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/adapty/ui/internal/utils/VisualValue;",
        "",
        "source",
        "Lcom/adapty/ui/internal/utils/StringSource;",
        "orderedTypes",
        "",
        "Lcom/adapty/ui/internal/utils/VisualValue$Type;",
        "(Lcom/adapty/ui/internal/utils/StringSource;Ljava/util/Set;)V",
        "getOrderedTypes",
        "()Ljava/util/Set;",
        "getSource",
        "()Lcom/adapty/ui/internal/utils/StringSource;",
        "Companion",
        "Type",
        "adapty-ui_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I

.field private static final ColorRegex:LcG1;

.field public static final Companion:Lcom/adapty/ui/internal/utils/VisualValue$Companion;


# instance fields
.field private final orderedTypes:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/adapty/ui/internal/utils/VisualValue$Type;",
            ">;"
        }
    .end annotation
.end field

.field private final source:Lcom/adapty/ui/internal/utils/StringSource;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/ui/internal/utils/VisualValue$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/ui/internal/utils/VisualValue$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/ui/internal/utils/VisualValue;->Companion:Lcom/adapty/ui/internal/utils/VisualValue$Companion;

    const/16 v0, 0x8

    sput v0, Lcom/adapty/ui/internal/utils/VisualValue;->$stable:I

    new-instance v0, LcG1;

    const-string v1, "^#([0-9A-Fa-f]{2}){3,4}$"

    invoke-direct {v0, v1}, LcG1;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/adapty/ui/internal/utils/VisualValue;->ColorRegex:LcG1;

    return-void
.end method

.method public constructor <init>(Lcom/adapty/ui/internal/utils/StringSource;Ljava/util/Set;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/utils/StringSource;",
            "Ljava/util/Set<",
            "+",
            "Lcom/adapty/ui/internal/utils/VisualValue$Type;",
            ">;)V"
        }
    .end annotation

    const-string v0, "source"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "orderedTypes"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/utils/VisualValue;->source:Lcom/adapty/ui/internal/utils/StringSource;

    iput-object p2, p0, Lcom/adapty/ui/internal/utils/VisualValue;->orderedTypes:Ljava/util/Set;

    return-void
.end method

.method public static final synthetic access$getColorRegex$cp()LcG1;
    .locals 1

    sget-object v0, Lcom/adapty/ui/internal/utils/VisualValue;->ColorRegex:LcG1;

    return-object v0
.end method


# virtual methods
.method public final getOrderedTypes()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Lcom/adapty/ui/internal/utils/VisualValue$Type;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/utils/VisualValue;->orderedTypes:Ljava/util/Set;

    return-object v0
.end method

.method public final getSource()Lcom/adapty/ui/internal/utils/StringSource;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/utils/VisualValue;->source:Lcom/adapty/ui/internal/utils/StringSource;

    return-object v0
.end method
