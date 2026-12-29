.class public interface abstract Lcom/adapty/ui/internal/utils/Binding;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lcom/adapty/internal/utils/InternalAdaptyApi;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/utils/Binding$DefaultImpls;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008g\u0018\u00002\u00020\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0004\u0010\u0005R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0007\u0010\u0008R\u0012\u0010\t\u001a\u00020\nX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000b\u0010\u000cR\u0012\u0010\r\u001a\u00020\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000e\u0010\u0005\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/adapty/ui/internal/utils/Binding;",
        "",
        "converter",
        "",
        "getConverter",
        "()Ljava/lang/String;",
        "converterParams",
        "getConverterParams",
        "()Ljava/lang/Object;",
        "scope",
        "Lcom/adapty/ui/internal/utils/Scope;",
        "getScope",
        "()Lcom/adapty/ui/internal/utils/Scope;",
        "variable",
        "getVariable",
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


# virtual methods
.method public abstract getConverter()Ljava/lang/String;
.end method

.method public abstract getConverterParams()Ljava/lang/Object;
.end method

.method public abstract getScope()Lcom/adapty/ui/internal/utils/Scope;
.end method

.method public abstract getVariable()Ljava/lang/String;
.end method
