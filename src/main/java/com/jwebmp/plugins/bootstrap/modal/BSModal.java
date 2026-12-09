package com.jwebmp.plugins.bootstrap.modal;

import com.jwebmp.core.base.angular.client.annotations.constructors.NgConstructorParameter;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.core.base.angular.client.annotations.structures.NgField;
import com.jwebmp.core.base.angular.client.annotations.structures.NgMethod;
import com.jwebmp.core.base.angular.client.services.interfaces.INgComponent;
import com.jwebmp.core.base.html.Div;
import com.jwebmp.core.base.html.interfaces.children.BodyChildren;
import com.jwebmp.core.base.html.interfaces.children.FormChildren;
import com.jwebmp.core.base.html.interfaces.children.ListItemChildren;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.plugins.ComponentInformation;
import com.jwebmp.plugins.bootstrap.BSSizes;
import com.jwebmp.plugins.bootstrap.modal.parts.BSModalBody;
import com.jwebmp.plugins.bootstrap.modal.parts.BSModalFooter;
import com.jwebmp.plugins.bootstrap.modal.parts.BSModalHeader;
import com.jwebmp.plugins.bootstrap.navbar.interfaces.BSNavBarChildren;

import java.util.ArrayList;
import java.util.List;

/**
 * Modal Modals are streamlined, but flexible dialog prompts powered by JavaScript. They support a number of use cases from user
 * notification to completely custom content and feature a handful of
 * helpful subcomponents, sizes, and more.
 * <p>
 *
 * @param <J>
 * @author GedMarc
 * @version 1.0
 * @since 9 Nov 2016
 */
@ComponentInformation(
        name = "Bootstrap Modals",
        description =
                "Modal\n" + "Use Bootstrap’s JavaScript modal plugin to add dialogs to your site for lightboxes, user "
                        + "notifications, or completely custom content.",
        url = "https://ng-bootstrap.github.io/#/components/modal/examples",
        wikiUrl = "https://github.com/GedMarc/JWebMP-BootstrapPlugin/wiki")
@NgImportReference(value = "NgbModal", reference = "@ng-bootstrap/ng-bootstrap", onParent = true)
@NgImportReference(value = "ModalDismissReasons", reference = "@ng-bootstrap/ng-bootstrap")
@NgConstructorParameter(value = "public modalService: NgbModal", onParent = true)
@NgField("closeResult? : string;")
@NgMethod("""
        private getDismissReason(reason: any): string {
            if (reason === ModalDismissReasons.ESC) {
              return 'by pressing ESC';
            } else if (reason === ModalDismissReasons.BACKDROP_CLICK) {
              return 'by clicking on a backdrop';
            } else {
              return `with: ${reason}`;
            }
          }""")
@NgMethod("")
public class BSModal<J extends BSModal<J>>
        extends Div<BSModalChildren, BSModalAttributes, BSModalFeatures, BSModalEvents, J>
        implements BSNavBarChildren, IBSModal<J>, BodyChildren, FormChildren, ListItemChildren, INgComponent<J> {

    @Override
    public List<String> methods() {
        List<String> list = INgComponent.super.methods();
        if (list == null) {
            list = new ArrayList<>();
        }
        list.add("openModal(content : any) {\n" + "\tthis.modalService.open(content, " + renderOptions() + ");\n"
                + "}\n");

        return list;
    }

    /**
     * The modal content
     */
    private BSModalHeader<?> modalHeader;
    /**
     * The modal content
     */
    private BSModalBody<?> modalContent;
    /**
     * The modal content
     */
    private BSModalFooter<?> modalFooter;

    private boolean backdrop = true;
    private boolean backdropStatic;
    private boolean centered;
    private boolean fullScreen;
    private BSSizes fullScreenBelow;
    private boolean keyboard = true;
    private BSSizes size;

    /**
     * Modal Modals are streamlined, but flexible dialog prompts powered by JavaScript. They support a number of use cases from user
     * notification to completely custom content and feature a handful of
     * helpful subcomponents, sizes, and more.
     */
    public BSModal() {
        setTag("ng-template");
    }

    /**
     * Gets the modal content pane
     *
     * @return
     */
    public BSModalBody<?> getModalBody() {
        if (modalContent == null) {
            modalContent = new BSModalBody<>();
        }
        return modalContent;
    }

    /**
     * Returns the modal header property: the modal content.
     *
     * @return the current modal header value, or {@code null} if it has not been set
     */
    public BSModalHeader<?> getModalHeader() {
        if (modalHeader == null) {
            modalHeader = new BSModalHeader<>();
        }
        return modalHeader;
    }

    /**
     * Sets the header section rendered at the top of the modal.
     *
     * @param modalHeader the header component
     *
     * @return this modal for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setModalHeader(BSModalHeader<?> modalHeader) {
        this.modalHeader = modalHeader;
        return (J) this;
    }

    /**
     * Sets the body section rendered in the middle of the modal.
     *
     * @param modalContent the body component
     *
     * @return this modal for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setModalBody(BSModalBody<?> modalContent) {
        this.modalContent = modalContent;
        return (J) this;
    }

    /**
     * Returns the modal footer property: the modal content.
     *
     * @return the current modal footer value, or {@code null} if it has not been set
     */
    public BSModalFooter<?> getModalFooter() {
        if (modalFooter == null) {
            modalFooter = new BSModalFooter<>();
        }
        return modalFooter;
    }

    /**
     * Sets the footer section rendered at the bottom of the modal.
     *
     * @param modalFooter the footer component
     *
     * @return this modal for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setModalFooter(BSModalFooter<?> modalFooter) {
        this.modalFooter = modalFooter;
        return (J) this;
    }

    public String getTemplateName() {
        return "content";
    }

    public <T extends IComponentHierarchyBase<?, ?>> T setCloseButton(T component) {
        component.asAttributeBase().addAttribute("(click)", "modal.close('Save click')");
        return component;
    }

    public String renderOptions() {
        String options = "{";
        if (!backdrop) {
            options += "backdrop:false,";
        }
        if (backdropStatic) {
            options += "backdrop:'static',";
        }
        if (centered) {
            options += "centered:true,";
        }
        if (keyboard) {
            options += "keyboard:true,";
        } else {
            options += "keyboard:false,";
        }
        if (size != null) {
            options += "size:'" + size + "',";
        }
        if (options.endsWith(",")) {
            options = options.substring(0, options.length() - 1);
        }
        options += "}";
        return options;
    }

    public <T extends IComponentHierarchyBase<?, ?>> T setOpenButton(T component) {
        component
                .asAttributeBase()
                .addAttribute("(click)", "this.modalService.open('" + getTemplateName() + "'," + renderOptions() + ")");
        return component;
    }

    @Override
    protected void init() {
        if (!isInitialized()) {
            addAttribute("#" + getTemplateName(), "");
            addAttribute("let-modal", "");

            if (modalHeader != null) {
                add(modalHeader);
            }
            if (modalContent != null) {
                add(modalContent);
            }
            if (modalFooter != null) {
                add(modalFooter);
            }
        }
        super.init();
    }

    public boolean isBackdropStatic() {
        return backdropStatic;
    }

    public J setBackdropStatic(boolean backdropStatic) {
        this.backdropStatic = backdropStatic;
        return (J) this;
    }

    /**
     * Returns this modal with only its methods
     *
     * @return
     */
    public IBSModal<?> asMe() {
        return this;
    }

    public boolean isBackdrop() {
        return backdrop;
    }

    public J setBackdrop(boolean backdrop) {
        this.backdrop = backdrop;
        return (J) this;
    }

    public boolean isCentered() {
        return centered;
    }

    public J setCentered(boolean centered) {
        this.centered = centered;
        return (J) this;
    }

    public boolean isFullScreen() {
        return fullScreen;
    }

    public J setFullScreen(boolean fullScreen) {
        this.fullScreen = fullScreen;
        return (J) this;
    }

    public BSSizes getFullScreenBelow() {
        return fullScreenBelow;
    }

    public J setFullScreenBelow(BSSizes fullScreenBelow) {
        this.fullScreenBelow = fullScreenBelow;
        return (J) this;
    }

    public boolean isKeyboard() {
        return keyboard;
    }

    public J setKeyboard(boolean keyboard) {
        this.keyboard = keyboard;
        return (J) this;
    }

    public BSSizes getSize() {
        return size;
    }

    public J setSize(BSSizes size) {
        this.size = size;
        return (J) this;
    }
}
